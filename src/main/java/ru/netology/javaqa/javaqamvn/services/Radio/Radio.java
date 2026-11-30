package ru.netology.javaqa.javaqamvn.services.Radio;

public class Radio {

    private int minVolume = 0;
    private int maxVolume = 100;
    private int currentVolume = maxVolume / 4;
    private int stationLowerLimit = 0;
    private int stationUpperLimit;
    private int currentStation = stationLowerLimit;

    public Radio() {
        this.stationUpperLimit = 9;
    }

    public Radio(int stationScaleSize) {
        stationUpperLimit = stationLowerLimit + stationScaleSize;
    }

    public void setCurrentVolume(int newCurrentVolume) {
        if (newCurrentVolume < minVolume) {
            return;
        }
        if (newCurrentVolume > maxVolume) {
            return;
        }
        currentVolume = newCurrentVolume;
    }

    public void setCurrentStation(int newCurrentStation) {
        if (newCurrentStation < stationLowerLimit) {
            currentStation = stationUpperLimit;
            return;
        }
        if (newCurrentStation > stationUpperLimit) {
            currentStation = stationLowerLimit;
            return;
        }
        currentStation = newCurrentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public int getStationUpperLimit() {
        return stationUpperLimit;
    }

    // Volume up/down в диапазоне 0...100
    public void increaseVolume(int increaseVolume) {
        if (currentVolume < maxVolume) {
            currentVolume = currentVolume + increaseVolume;
        }
    }

    public void decreaseVolume(int decreaseVolume) {
        if (currentVolume > minVolume) {
            currentVolume = currentVolume + decreaseVolume;
        }
    }

    // Station +/- по кругу 0...9
    public void changeStationUp(int changeStationUp) {
        if (currentStation < stationUpperLimit) {
            currentStation = currentStation + changeStationUp;
        } else {
            currentStation = stationLowerLimit;
        }
    }

    public void changeStationDown(int changeStationDown) {
        if (currentStation > stationLowerLimit) {
            currentStation = currentStation + changeStationDown;
        } else {
            currentStation = stationUpperLimit;
        }
    }

}
