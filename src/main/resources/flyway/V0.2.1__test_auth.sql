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

INSERT INTO PAJAMAS_AUTH.T_ROLES
(ID, CREATE_DATE, CREATE_USER_ID, UPDATE_DATE, UPDATE_USER_ID, CODE, NAME)
VALUES (-1, CURRENT_TIMESTAMP, 0, CURRENT_TIMESTAMP, 0, 'TESTER', 'a tester')
;

INSERT INTO PAJAMAS_AUTH.T_ENDPOINTS
(ID, CREATE_DATE, CREATE_USER_ID, UPDATE_DATE, UPDATE_USER_ID, "GROUP", APP_NAME, PATTERN, METHOD, DESCRIPTION)
VALUES (-1, CURRENT_TIMESTAMP, 0, CURRENT_TIMESTAMP, 0, '', '', 'auth/authorized', 'PUT', 'test for authorization')
;

INSERT INTO PAJAMAS_AUTH.T_USER_ROLES
(ID, CREATE_DATE, CREATE_USER_ID, UPDATE_DATE, UPDATE_USER_ID, USER_ID, ROLE_ID)
VALUES (-1, CURRENT_TIMESTAMP, 0, CURRENT_TIMESTAMP, 0, -1, -1)
;

INSERT INTO PAJAMAS_AUTH.T_ROLE_ENDPOINTS
(ID, CREATE_DATE, CREATE_USER_ID, UPDATE_DATE, UPDATE_USER_ID, ROLE_ID, ENDPOINT_ID)
VALUES (-1, CURRENT_TIMESTAMP, 0, CURRENT_TIMESTAMP, 0, -1, -1)
;
