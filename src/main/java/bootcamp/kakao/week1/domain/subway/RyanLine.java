package bootcamp.kakao.week1.domain.subway;

import bootcamp.kakao.week1.domain.Station;

/// 라이언-선은 지하철에서 모든 역에 정차한다.
public class RyanLine extends Subway implements Runnable {

    public RyanLine() {
        super("라이언 라인", Station.getAllStations(), 0, 10, false);
    }

    /**
     * 한 구간(현재역 -> 다음역) 운행 + 정차 + 하차 여부 질의
     * - 모든 역에 정차
     * - speed가 클수록 더 빨리 도착하도록
     */
    @Override
    public void stop() throws InterruptedException {

        int lastIdx = getStationList().size() - 1;
        /// 종점이 올 때까지 실행
        while (getCurrentIndex() < lastIdx) {

            /// 출발
            drive();

            /// 이동하기
            moveNext();

            /// 도착 및 문 열기
            announce();
            arrive();
            open();

            /// 탑승한 유저에게만 물어보기
            if (isBoard()) {
                boolean asked = askWalkOut();

                /// 내린다면, 그대로 하차
                if (asked) {
                    walkOut();
                    close();
                    break;
                }
            }
            close();
        }
    }

    @Override
    public void run() {

        try {
            stop();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("[라이언 라인] - 운행 종료");
    }
}
