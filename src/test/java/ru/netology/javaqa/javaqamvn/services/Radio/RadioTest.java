package ru.netology.javaqa.javaqamvn.services.Radio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class RadioTest {

    @Test
    public void shouldTestStationDefUpperLimit() {
        Radio station = new Radio();

        Assertions.assertEquals(9, station.getStationUpperLimit());
        Assertions.assertEquals(0, station.getCurrentStation());
    }

    @Test
    public void shouldSetStationUpperLimit() {
        Radio station = new Radio(19);

        Assertions.assertEquals(19, station.getStationUpperLimit());
        Assertions.assertEquals(0, station.getCurrentStation());
    }

    @Test
    public void shouldSetCurrentStation() {
        Radio station = new Radio();

        Assertions.assertEquals(0, station.getCurrentStation());
    }

    @Test
    public void shouldTestStationUpperLimit() {
        Radio station = new Radio();
        station.setCurrentStation(9);
        station.setCurrentStation(10);

        Assertions.assertEquals(0, station.getCurrentStation());
    }

    @Test
    public void shouldTestStationDefLowerLimit() {
        Radio station = new Radio();
        station.setCurrentStation(0);
        station.setCurrentStation(-1);

        Assertions.assertEquals(9, station.getCurrentStation());
    }

    @Test
    public void shouldTestStationLowerLimit() {
        Radio station = new Radio(19);
        station.setCurrentStation(0);
        station.changeStationDown(-1);

        Assertions.assertEquals(19, station.getCurrentStation());
    }


    @Test
    public void shouldIncreaseCurrentStation() {
        Radio station = new Radio();
        station.setCurrentStation(4);
        station.changeStationUp(+1);

        Assertions.assertEquals(5, station.getCurrentStation());
    }

    @Test
    public void shouldDecreaseCurrentStation() {
        Radio station = new Radio();
        station.setCurrentStation(5);
        station.changeStationDown(-1);

        Assertions.assertEquals(4, station.getCurrentStation());
    }

    @Test
    public void shouldChangeCurrentStationToNine() {
        Radio station = new Radio();
        station.setCurrentStation(0);
        station.changeStationDown(-1);

        Assertions.assertEquals(9, station.getCurrentStation());
    }

    @Test
    public void shouldChangeCurrentStationToNineTeen() {
        Radio station = new Radio(19);
        station.setCurrentStation(0);
        station.changeStationDown(-1);

        Assertions.assertEquals(19, station.getCurrentStation());
    }

    @Test
    public void shouldChangeCurrentStationToZero() {
        Radio station = new Radio();
        station.setCurrentStation(9);
        station.changeStationUp(1);

        Assertions.assertEquals(0, station.getCurrentStation());
    }

    @Test
    public void shouldGetCurrentVolume() {
        Radio volume = new Radio();

        Assertions.assertEquals(25, volume.getCurrentVolume());
    }

    @Test
    public void shouldChangeUpCurrentVolume() {
        Radio volume = new Radio();
        volume.setCurrentVolume(100);

        Assertions.assertEquals(100, volume.getCurrentVolume());
    }

    @Test
    public void shouldKeepCurrentVolumeAt100() {
        Radio volume = new Radio();
        volume.setCurrentVolume(100);
        volume.setCurrentVolume(101);

        Assertions.assertEquals(100, volume.getCurrentVolume());
    }

    @Test
    public void shouldKeepCurrentVolumeAt0() {
        Radio volume = new Radio();
        volume.setCurrentVolume(0);
        volume.setCurrentVolume(-1);

        Assertions.assertEquals(0, volume.getCurrentVolume());
    }

    @Test
    public void shouldTestVolumeUpperLimit() {
        Radio volume = new Radio();
        volume.setCurrentVolume(100);
        volume.increaseVolume(+1);

        Assertions.assertEquals(100, volume.getCurrentVolume());
    }

    @Test
    public void shouldTestVolumeLowerLimit() {
        Radio volume = new Radio();
        volume.setCurrentVolume(0);
        volume.decreaseVolume(-1);

        Assertions.assertEquals(0, volume.getCurrentVolume());
    }

    @Test
    public void shouldIncreaseCurrentVolume() {
        Radio volume = new Radio();
        volume.setCurrentVolume(49);
        volume.increaseVolume(1);

        Assertions.assertEquals(50, volume.getCurrentVolume());
    }

    @Test
    public void shouldDecreaseCurrentVolume() {
        Radio volume = new Radio();
        volume.setCurrentVolume(49);
        volume.decreaseVolume(-1);

        Assertions.assertEquals(48, volume.getCurrentVolume());

    }

    @Test
    public void shouldNotDecreaseCurrentVolumeAtLowerLimit() {
        Radio volume = new Radio();
        volume.setCurrentVolume(0);
        volume.decreaseVolume(-1);

        Assertions.assertEquals(0, volume.getCurrentVolume());
    }

}
