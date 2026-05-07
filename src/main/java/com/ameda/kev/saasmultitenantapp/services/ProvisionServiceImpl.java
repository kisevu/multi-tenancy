package com.ameda.kev.saasmultitenantapp.services;

import com.ameda.kev.saasmultitenantapp.entities.Tenant;
import com.ameda.kev.saasmultitenantapp.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.flywaydb.core.Flyway;

import javax.sql.DataSource;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ProvisionServiceImpl implements ProvisioningService{

    /**
    *  The logic here deals with the dynamic provision of the flyway migration properties from the codes,
     *  here. <br/>
     *
    * */
    private final TenantRepository tenantRepository;
    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;

    @Override
    public void provisionTenant(final Tenant tenant) {

        final String schemaName = "tenant_" + tenant.getCompanyCode()
                .toLowerCase();

        try{
            log.info("Provision tenant: {} (company name: {})",tenant.getCompanyName(),schemaName);
            // create the postgres schema
            createSchema(schemaName);
            log.info("Schema created successfully.");
            //Run the flyway migration for the schema
            runTenantMigration(schemaName);
            // initialize the default data (optional)
            initializeDefaultDate(schemaName,tenant);
        }catch(final Exception e){
            log.error(" Error provisioning tenant: {}", tenant.getCompanyName());
            //rollback, drop the schema creation.
            try{
                dropSchema(schemaName);
            }catch (final Exception ex){
                log.error("Error dropping the schema :{}", schemaName, ex);
            }
            throw new RuntimeException("Failed to provision a tenant.");
        }
    }

    private void dropSchema(String schemaName) {
        final String sql = String.format("DROP SCHEMA IF NOT EXISTS %s", schemaName);
        this.jdbcTemplate.execute(sql);
    }

    private void initializeDefaultDate(final String schemaName, final Tenant tenant) {
        log.info("Initializing default data for tenant: {}", tenant.getCompanyName());
        // here you can add default data initialization code
    }

    private void createSchema(final String schemaName) {
        final String sql = String.format("CREATE SCHEMA IF NOT EXISTS %s", schemaName);
        this.jdbcTemplate.execute(sql);
    }

    private void runTenantMigration(String schemaName) {
        log.info("Running tenant migration for schema: {}", schemaName);;
        final Flyway tenantFlyway = Flyway.configure()
                .dataSource(this.dataSource)
                .schemas(schemaName)
                .locations("classpath:db/migration/tenant")
                .baselineOnMigrate(true)
                .table("flyway_schema_history")
                .validateOnMigrate(true)
                .cleanDisabled(true)
                .load();
        log.info("Tenant flyway migration started...");
        tenantFlyway.migrate();
        log.info("Tenant flyway migration completed.");
    }

}
