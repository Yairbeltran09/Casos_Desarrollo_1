package io.bootify.my_appdesarrollo.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@Configuration
@EntityScan("io.bootify.my_appdesarrollo.domain")
@EnableJpaRepositories("io.bootify.my_appdesarrollo.repos")
@EnableTransactionManagement
public class DomainConfig {
}
