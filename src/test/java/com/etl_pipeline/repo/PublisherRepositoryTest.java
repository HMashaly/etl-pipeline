package com.etl_pipeline.repo;

import com.etl_pipeline.entity.affiliate.Publisher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
@ActiveProfiles("test")
class PublisherRepositoryTest {

    @Autowired
    private PublisherRepository publisherRepo;

    @Test
    void testFindAllPublishers() {
//        List<Publisher> publishers = publisherRepo.findAll();
//
//        assertThat(publishers).hasSize(3);
//        assertThat(publishers.get(0).getName()).isEqualTo("Alice Johnson");
    }
}

