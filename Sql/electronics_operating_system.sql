create table if not exists electronics_operating_system(
os_id bigint not null,
os_name varchar(255) null,
os_version varchar(255) null,
kernel_type varchar(255) null,
supported_architecture varchar(255) null,
manufacturer varchar(255) null,
release_date varchar(255) null,
end_of_support_date varchar(255) null,
license_type varchar(255) null,
security_patch_level varchar(255) null,
status varchar(255) null,
constraint electronics_operating_system_pk primary key(os_id));