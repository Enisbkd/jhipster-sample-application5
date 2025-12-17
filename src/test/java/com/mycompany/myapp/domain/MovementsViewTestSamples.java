package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class MovementsViewTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static MovementsView getMovementsViewSample1() {
        return new MovementsView()
            .id(1L)
            .conveyorCode("conveyorCode1")
            .conveyorDescription("conveyorDescription1")
            .operation(1)
            .employeeCode("employeeCode1")
            .firstName("firstName1")
            .lastName("lastName1")
            .chipcode1("chipcode11")
            .chipcode2("chipcode21")
            .modelCode("modelCode1")
            .modelDescription("modelDescription1")
            .sizeCode("sizeCode1")
            .sizeDescription("sizeDescription1")
            .indicator(1);
    }

    public static MovementsView getMovementsViewSample2() {
        return new MovementsView()
            .id(2L)
            .conveyorCode("conveyorCode2")
            .conveyorDescription("conveyorDescription2")
            .operation(2)
            .employeeCode("employeeCode2")
            .firstName("firstName2")
            .lastName("lastName2")
            .chipcode1("chipcode12")
            .chipcode2("chipcode22")
            .modelCode("modelCode2")
            .modelDescription("modelDescription2")
            .sizeCode("sizeCode2")
            .sizeDescription("sizeDescription2")
            .indicator(2);
    }

    public static MovementsView getMovementsViewRandomSampleGenerator() {
        return new MovementsView()
            .id(longCount.incrementAndGet())
            .conveyorCode(UUID.randomUUID().toString())
            .conveyorDescription(UUID.randomUUID().toString())
            .operation(intCount.incrementAndGet())
            .employeeCode(UUID.randomUUID().toString())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString())
            .chipcode1(UUID.randomUUID().toString())
            .chipcode2(UUID.randomUUID().toString())
            .modelCode(UUID.randomUUID().toString())
            .modelDescription(UUID.randomUUID().toString())
            .sizeCode(UUID.randomUUID().toString())
            .sizeDescription(UUID.randomUUID().toString())
            .indicator(intCount.incrementAndGet());
    }
}
