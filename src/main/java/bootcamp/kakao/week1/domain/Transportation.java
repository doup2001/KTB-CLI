package bootcamp.kakao.week1.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/// 부모 클래스
public class Transportation {

    // 이름 컬럼
    private String name;

    // 정차하는 역 목록
    List<Station> stationList = new ArrayList<>();

    // 현재 역의 인덱스
    private int currentIndex;

    // 이동 속도
    private int speed;

    // 탑승여부
    private boolean isBoard;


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
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getLabel() + "에서 출발합니다.");
    }

    /**
     * 도착하는 함수
     */
    public void arrive(){
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getLabel() + "에 도착하였습니다.");
    }

    /**
     * 유저가 내릴 건지 물어보는 함수
     */
    public boolean askWalkOut() {
        System.out.println("[" + getName() + "] " +"이번 역에서 하차하시겠습니까 ?");

        /// 스캐너
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        /// 입력 값을 다 소문자로 변환 후 체크
        String lowerCase = line.toLowerCase();
        if (lowerCase.equals("y") || lowerCase.equals("yes")) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 유저가 탑승하는 함수
     */
    public void walkIn() {

        isBoard = true;
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getLabel() + "에서 [" + getName() + "] 의 교통수단에 탑승했습니다.");
    }

    /**
     * 유저가 내리는 함수
     */
    public void walkOut(){

        isBoard = false;
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getLabel() + "에서 내립니다.");
    }

    /**
     * 인덱스를 바탕으로 다음 역으로 이동하는 함수
     */
    public void moveNext(){
        System.out.println("[" + getName() + "] " + "이동중입니다....");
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

        System.out.println("[" + getName() + "] " + "이번 정류장은 " + station.getLabel() + "입니다. 다음 정류장은 " + nextStation.getLabel());
    }

    /**
     * 문이 열리는 함수
     */
    public void open() {
        System.out.println("[" + getName() + "] " + "문이 열렸습니다.");
    }

    /**
     * 문이 닫히는 함수
     */
    public void close() {
        System.out.println("[" + getName() + "] " + "문이 닫힙니다.");
    }

    /// 가져오는 Getter
    public String getName() {

        String isBoarding = isBoard ? "✨탑승중✨" : "";
        return isBoarding + name;
    }

    public List<Station> getStationList() {
        return stationList;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getSpeed() {
        int base = 12000;
        return base / speed;
    }

    public boolean isBoard() {
        return isBoard;
    }

}
