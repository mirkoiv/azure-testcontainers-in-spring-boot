package example.testcontainers.azure.eventhubs;

import com.azure.messaging.eventhubs.EventData;
import com.azure.messaging.eventhubs.EventHubProducerClient;
import example.testcontainers.azure.TestStreamBinderConfiguration;
import example.testcontainers.azure.fakes.EventRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.awaitility.Awaitility.await;

@SpringBootTest
@ActiveProfiles("stream-binder")
@Import(TestStreamBinderConfiguration.class)
public class EventHubStreamBinderTests extends AbstractIntegrationTest {

    @Autowired
    private EventHubProducerClient producerClient;

    @Autowired
    private EventRepository eventRepository;

    @BeforeEach
    void setUp() {
        eventRepository.clear();
    }

    @AfterEach
    void tearDown() {

    }

    @Test
    void streamConsumerTest() {
        producerClient.send(List.of(new EventData("Test event")));

        await().atMost(Duration.ofSeconds(5))
                .untilAsserted(() -> {
                            assertThat(eventRepository.count()).isEqualTo(1);
                            assertThat(eventRepository.get(0)).isEqualTo("Test event");
                        }
                );
    }
}
