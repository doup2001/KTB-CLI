package bootcamp.kakao.week1.domain.bus;

import bootcamp.kakao.week1.domain.Station;

import java.util.List;

/// 일반버스는 모든 버스정류장을 들렀다가 이동한다.
public class CityBus extends Bus implements Runnable{

    /// 기본 생성자
    public CityBus() {
        super("시외버스", Station.getAllStations(), 0, 5, false);
    }


    @Override
    public void stop(boolean bell) {

    }

    @Override
    public void run() {

        System.out.println("[일반 버스] - 작동 되었습니다.");


    }
}
