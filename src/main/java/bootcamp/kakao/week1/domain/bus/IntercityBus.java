package bootcamp.kakao.week1.domain.bus;

import bootcamp.kakao.week1.domain.Station;

import java.util.List;

/// 시외버스는 한번에 KTB 버스정류장으로 이동한다.
public class IntercityBus extends Bus {

    /// 생성자
    public IntercityBus(String name, List<Station> stationList, int currentIndex, int speed, boolean isBell) {
        super(name, stationList, currentIndex, speed, isBell);
    }

    @Override
    public void stop(boolean bell) {

    }

}
