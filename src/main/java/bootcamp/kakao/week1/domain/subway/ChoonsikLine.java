package bootcamp.kakao.week1.domain.subway;

import bootcamp.kakao.week1.domain.Station;

/// 춘식이-선(급행)는 지하철에서 홀수 역만 지나간다.
public class ChoonsikLine extends Subway implements Runnable {

    /// 기본 생성자
    public ChoonsikLine() {
        super("춘식이 라인", Station.getAllStations(), 0, 20, false);
    }

    /**
     * 일부 역에서는 정차를 하지 않는 메서드 입니다.
     */
    public void announceSkip() {
        System.out.println("[" + getName() + "] " + Station.fromIndex(getCurrentIndex()).getLabel() + "을 정차하지 않고 통과합니다.");
    }

    /// 운행조건 함수
    @Override
    public void stop() throws InterruptedException {

        int lastIdx = getStationList().size() - 1;

        /// 종점이 올 때까지 실행
        while (getCurrentIndex() < lastIdx) {

            /// 출발
            drive();

            /// 이동하기(딜레이는 속도에 따라서 진행)
            moveNext();

            /// 홀수인 경우에만 정차합니다.
            if (getCurrentIndex() % 2 == 0) {

                /// 안내,도착,문 열기
                announce();
                arrive();
                open();

                /// 스캐너는 동기처리이기에 탑승한 교통수단만, 하차할 지 물어보기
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

            } else {
                /// 짝수인덱스 역은 그냥 지나갑니다.
                announceSkip();
            }
        }
    }


    /**
     * Runnable 에서 사용되는 함수
     */
    @Override
    public void run() {

        try {
            stop();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("[춘식이 라인] - 운행 종료");
    }


}
