package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.example.DomainModel.Human;
import org.example.DomainModel.BabelFish;
import org.example.DomainModel.Item;
import org.example.DomainModel.ArthurMentalState;
import org.example.DomainModel.FishState;


public class DomainModelTest {

    private Human arthur;
    private BabelFish fish;
    
    private Item cornFlakes;
    private Item dentrassiUnderwear;
    private Item alienMattress;

    @BeforeEach
    public void setUp() {
        arthur = new Human("Arthur Dent", 50);
        fish = new BabelFish();
        
        cornFlakes = new Item("Пакет кукурузных хлопьев", 3);
        dentrassiUnderwear = new Item("Нижнее белье дентрасси", -2);
        alienMattress = new Item("Скворншельские матрацы", -4);
    }

    @Test
    public void testArthurMentalStateBoundaries() {
        Human testArthur = new Human("Arthur", 0);
        
        testArthur.setStressLevel(0);
        assertEquals(ArthurMentalState.CONFIDENT, testArthur.getMentalState());
        testArthur.setStressLevel(30);
        assertEquals(ArthurMentalState.CONFIDENT, testArthur.getMentalState());

        testArthur.setStressLevel(31);
        assertEquals(ArthurMentalState.BLINKING_AND_CONFUSED, testArthur.getMentalState());
        testArthur.setStressLevel(70);
        assertEquals(ArthurMentalState.BLINKING_AND_CONFUSED, testArthur.getMentalState());

        testArthur.setStressLevel(71);
        assertEquals(ArthurMentalState.PANIC, testArthur.getMentalState());
        testArthur.setStressLevel(100);
        assertEquals(ArthurMentalState.PANIC, testArthur.getMentalState());
    }

    @Test
    public void testFishStateTransition_Success() {
        assertEquals(FishState.IN_BOTTLE, fish.getState(), "Изначально рыбка во флаконе");

        fish.extractFromBottle();
        assertEquals(FishState.IN_TRANSIT, fish.getState(), "Рыбка извлечена");

        fish.passTime(3);
        assertEquals(FishState.IN_TRANSIT, fish.getState(), "Рыбка всё ещё жива в воздухе");

        arthur.acceptFish(fish);
        assertEquals(FishState.IN_EAR, fish.getState(), "Рыбка успешно помещена в ухо");
        assertTrue(arthur.hasFish(), "У Артура теперь есть рыбка в ухе");
    }

    @Test
    public void testFishStateTransition_DeathByTimeout() {
        fish.extractFromBottle();
        fish.passTime(6);

        assertEquals(FishState.DEAD, fish.getState(), "Рыбка должна погибнуть");

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            fish.putInEar();
        });
        assertEquals("Нельзя засунуть мертвую рыбку в ухо!", exception.getMessage());
    }


    @Test
    public void testObservationLogicAndComfort() {
        assertEquals(50, arthur.getStressLevel(), "Начальный стресс");

        arthur.observeItem(dentrassiUnderwear);
        assertEquals(70, arthur.getStressLevel());
        assertEquals(ArthurMentalState.BLINKING_AND_CONFUSED, arthur.getMentalState());

        arthur.observeItem(alienMattress);
        assertEquals(100, arthur.getStressLevel());
        assertEquals(ArthurMentalState.PANIC, arthur.getMentalState());

        arthur.observeItem(cornFlakes);
        assertEquals(70, arthur.getStressLevel());
        assertEquals(ArthurMentalState.BLINKING_AND_CONFUSED, arthur.getMentalState(), 
                "Увидел хлопья, успокоился");
    }
}