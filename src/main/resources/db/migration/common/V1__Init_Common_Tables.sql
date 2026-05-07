create table tenants
(
    deleted         boolean      not null,
    created_at      timestamp(6) not null,
    updated_at      timestamp(6),
    admin_email     varchar(255) not null
        unique,
    admin_full_name varchar(255) not null,
    admin_password  varchar(255) not null,
    admin_username  varchar(255) not null
        unique,
    company_code    varchar(255) not null
        unique,
    company_name    varchar(255) not null,
    email           varchar(255) not null
        unique,
    id              varchar(255) not null
        primary key,
    status          varchar(255) not null
        constraint tenants_status_check
            check (status IN ('PENDING', 'ACTIVE', 'SUSPENDED', 'INACTIVE'))
);

create table users
(
    deleted         boolean      not null,
    enabled         boolean,
    created_at      timestamp(6) not null,
    updated_at      timestamp(6),
    created_by      varchar(255) not null,
    email           varchar(255) not null
        unique,
    first_name      varchar(255) not null,
    id              varchar(255) not null
        primary key,
    last_name       varchar(255) not null,
    password        varchar(255) not null,
    role            varchar(255) not null
        constraint users_role_check
            check (role IN ('ROLE_PLATFORM_ADMIN', 'ROLE_COMPANY_ADMIN', 'ROLE_ADMINISTRATOR', 'ROLE_USER', 'ROLE_SALES_OPERATOR')),
    tenant_id       varchar(255)
        constraint fk_user_tenant_id
            references tenants,
    updated_by      varchar(255),
    username        varchar(255) not null
        unique
);