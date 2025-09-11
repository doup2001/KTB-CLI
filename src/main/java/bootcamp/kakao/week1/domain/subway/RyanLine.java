package bootcamp.kakao.week1.domain.subway;

import bootcamp.kakao.week1.domain.Station;

/// 라이언-선은 지하철에서 모든 역에 정차한다.
public class RyanLine extends Subway implements Runnable {

    public RyanLine() {
        super("라이언 라인", Station.getAllStations(), 0, 5, false);
    }

    /**
     * 한 구간(현재역 -> 다음역) 운행 + 정차 + 하차 여부 질의
     * - 모든 역에 정차
     * - speed가 클수록 더 빨리 도착하도록
     */
    @Override
    public void stop() {

        int lastIdx = getStationList().size() - 1;
        /// 종점이 올 때까지 실행
        while (getCurrentIndex() < lastIdx) {

            /// 방송 및 출발
            announce();
            drive();

            /// 이동 시간: 기본 속도를 해당하는 speed에 따라서 나누기
            try {
                moveNext();
                Thread.sleep(getSpeed());
            } catch (InterruptedException ignored) {}

            /// 도착 및 문 열기
            arrive();
            open();

            try {
                /// 내릴지 물어보기
                boolean asked = askWalkOut();

                /// 문 열리는 대기 시간
                Thread.sleep(250);

                /// 내린다면, 그대로 하차
                if (asked) {
                    walkOut();
                    break;
                } else {
                    /// 아니라면 문닫기
                    close();
                }
            }
            catch (InterruptedException ignored) {}
        }
    }

    @Override
    public void run() {
        System.out.println("[라이언 라인] - 작동되었습니다");
        stop();
        System.out.println("[라이언 라인] - 운행 종료");
    }
}
