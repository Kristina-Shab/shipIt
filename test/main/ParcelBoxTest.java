package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {
    static ParcelBox<FragileParcel> parcelBox;

    @BeforeEach
    void BeforeEach() {
        parcelBox = new ParcelBox<>(500);
    }

    @Test
    void shouldAddInBoxFragileWhenWeightDoesNotExceedRemainingCapacity() {
        FragileParcel parcel = new FragileParcel(null, 400, null, 0);
        parcelBox.addParcel(parcel);
        assertTrue(parcelBox.getAllParcels().contains(parcel),
                "Посылка должна быть добавлена в коробку, если ее вес меньше допустимого");
    }

    @Test
    void shouldAddInBoxFragileWhenWeightExactlyEqualsRemainingCapacity() {
        FragileParcel parcel = new FragileParcel(null, 500, null, 0);
        parcelBox.addParcel(parcel);
        assertTrue(parcelBox.getAllParcels().contains(parcel),
                "Посылка должна быть добавлена в коробку, если ее вес точно равен допустимому");
    }

    @Test
    void shouldNotAddInBoxFragileWhenWeightExceedsRemainingCapacity() {
        FragileParcel parcel = new FragileParcel(null, 501, null, 0);
        parcelBox.addParcel(parcel);
        assertFalse(parcelBox.getAllParcels().contains(parcel),
                "Посылка не должна быть добавлена в коробку, если ее вес превышает допустимый");
    }

    @Test
    void shouldStopAddingInBoxFragileWhenLimitExceeded() {
        FragileParcel parcel1 = new FragileParcel(null, 100, null, 0);
        FragileParcel parcel2 = new FragileParcel(null, 250, null, 0);
        FragileParcel parcel3 = new FragileParcel(null, 300, null, 0);

        parcelBox.addParcel(parcel1);
        parcelBox.addParcel(parcel2);
        parcelBox.addParcel(parcel3);

        assertEquals(2, parcelBox.getAllParcels().size(),
                "Должно быть добавлено только две посылки, чтобы не превысить лимит");
        assertTrue(parcelBox.getAllParcels().contains(parcel1));
        assertTrue(parcelBox.getAllParcels().contains(parcel2));
        assertFalse(parcelBox.getAllParcels().contains(parcel3));
    }
}
