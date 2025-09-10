package bootcamp.kakao.week1.domain;

import java.util.ArrayList;
import java.util.List;

/// 부모 클래스
public abstract class Transportation {

    // 이름 컬럼
    private String name;

    // 정차하는 역 목록
    List<Station> stationList = new ArrayList<>();

    // 현재 역의 인덱스
    private int currentIndex;

    // 이동 속도
    private int speed;


    /// 생성자
    public Transportation(String name, List<Station> stationList, int currentIndex, int speed) {
        this.name = name;
        this.stationList = stationList;
        this.currentIndex = currentIndex;
        this.speed = speed;
    }


    /**
     * 출발하는 함수
     */
    public void drive(){
        System.out.println(Station.fromIndex(currentIndex) + "역에서 출발합니다.");
    }

    /**
     * 도착하는 함수
     */
    public void arrive(){
        System.out.println(Station.fromIndex(currentIndex) + "역에서 도착하였습니다.");
    }


    /**
     * 유저가 내리는 함수
     */
    public void walkOut(){
        System.out.println(Station.fromIndex(currentIndex) + "역에서 내립니다.");
    }

    /**
     * 인덱스를 바탕으로 다음 역으로 이동하는 함수
     */
    public void moveNext(){
        currentIndex++;
    }

    /**
     * 현재 역이 어디인지 소개하는 함수
     */
    public void announce(){

        /// 역 정보 추출하기
        Station station = Station.fromIndex(currentIndex);

        /// 다음 역 정보 추출하기
        Station nextStation = Station.fromIndex(currentIndex + 1);

        System.out.println("이번 정류장은 " + station.getLabel() + "입니다. 다음 정류장은 " + nextStation.getLabel());
    }
    

    /// 가져오는 Getter
    public String getName() {
        return name;
    }

    public List<Station> getStationList() {
        return stationList;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getSpeed() {
        return speed;
    }

}
