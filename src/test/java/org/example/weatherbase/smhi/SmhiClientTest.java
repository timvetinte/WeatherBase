package org.example.weatherbase.smhi;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmhiClientTest {

    private final SmhiClient client = new SmhiClient();


    private final String row = "2020-07-01 06:00:01;2020-07-02 06:00:00;2020-07-01;12.4;G";

    @Test
    void emptyTextGivesEmptyList() {
        List<SmhiObservation> result = client.parseCsv("");

        assertTrue(result.isEmpty());
    }

    @Test
    void oneRowGivesOneObservation() {
        List<SmhiObservation> result = client.parseCsv(row);

        assertEquals(1, result.size());
    }

    @Test
    void observationHasCorrectDate() {
        List<SmhiObservation> result = client.parseCsv(row);

        assertEquals("2020-07-01", result.get(0).getRef());
    }
}
