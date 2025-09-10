package bootcamp.kakao.week1.domain.bus;

import bootcamp.kakao.week1.domain.Station;

import java.util.List;

/// 일반버스는 모든 버스정류장을 들렀다가 이동한다.
public class CityBus extends Bus{

    /// 생성자
    public CityBus(String name, List<Station> stationList, int currentIndex, int speed, boolean isBell) {
        super(name, stationList, currentIndex, speed, isBell);
    }

    @Override
    public void stop(boolean bell) {

    }
}
