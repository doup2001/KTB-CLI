package bootcamp.kakao.week1.domain.bus;

import bootcamp.kakao.week1.domain.Station;

/// 시외버스는 한번에 KTB 버스정류장으로 이동한다.
public class IntercityBus extends Bus implements Runnable{

    /// 생성자
    public IntercityBus() {
        super("시외버스", Station.getAllStations(), 0, 8, false);

    }

    @Override
    public void stop(boolean bell) {

    }

    @Override
    public void run() {
        System.out.println("[시외 버스] - 작동 되었습니다.");

    }
}
