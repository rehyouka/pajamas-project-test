/*
 * Copyright 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

-- create schema
CREATE SCHEMA PAJAMAS_TEST;

-- create table albums
create table PAJAMAS_TEST.T_ALBUM
(
    ID             BIGINT auto_increment,
    REGION         CHARACTER VARYING(4)     not null,
    ARTIST         CHARACTER VARYING(64)    not null,
    RELEASED       INTEGER                  not null,
    TITLE          CHARACTER VARYING(128)   not null,
    DEL            BIGINT                   not null,
    DEL_DATE       TIMESTAMP,
    VER            INTEGER                  not null,
    CREATE_USER_ID BIGINT                   not null,
    CREATE_DATE    TIMESTAMP                not null,
    UPDATE_USER_ID BIGINT                   not null,
    UPDATE_DATE    TIMESTAMP                not null,
    COUNT          INT                      not null default 0,
    constraint PK_T_ALBUM primary key (ID)
);

-- data
INSERT INTO PAJAMAS_TEST.T_ALBUM
(ID, CREATE_DATE, CREATE_USER_ID, UPDATE_DATE, UPDATE_USER_ID, DEL, VER, REGION, ARTIST, released, TITLE)
VALUES (-1, CURRENT_TIMESTAMP, 0, CURRENT_TIMESTAMP, 0, 0, 0, 'CN', 'Chace', 2025, 'Anti-People Pleaser')
;