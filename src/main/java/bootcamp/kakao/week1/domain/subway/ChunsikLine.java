package bootcamp.kakao.week1.domain.subway;

import bootcamp.kakao.week1.domain.Station;

import java.util.List;

/// 춘식이-선(급행)는 지하철에서 홀수 역만 지나간다.
public class ChunsikLine extends Subway {


    /// 생성자
    public ChunsikLine(String name, List<Station> stationList, int currentIndex, int speed, boolean open) {
        super(name, stationList, currentIndex, speed, open);
    }

    /// 운행조건 함수
    @Override
    public void stop() {

    }
}
