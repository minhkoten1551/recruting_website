-- populate permission
INSERT INTO permission(id, resource, action) VALUES(nextval(permission_id_seq), 'question', 'write');
INSERT INTO permission(id, resource, action) VALUES(nextval(permission_id_seq), 'question', 'read');
INSERT INTO permission(id, resource, action) VALUES(nextval(permission_id_seq), 'question', 'update');
INSERT INTO permission(id, resource, action) VALUES(nextval(permission_id_seq), 'question', 'delete');
-- configure _roles table
INSERT INTO _roles(id, name) VALUES(nextval('_roles_id_seq'), 'ADMIN');
INSERT INTO _roles(id, name) VALUES(nextval('_roles_id_seq'), 'RECRUITER');
INSERT INTO _roles(id, name) VALUES(nextval('_roles_id_seq'), 'INTERVIEWER');
INSERT INTO _roles(id, name) VALUES(nextval('_roles_id_seq'), 'CANDIDATE');

-- Configure roles_permissions table
-- ADMIN role
-- meeting access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 1);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 2);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 3);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 4);
-- job post access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 5);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 6);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 7);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 8);
-- resume access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 9);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 10);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 11);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 12);
-- application access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 13);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 14);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 15);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 16);
-- tag access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 17);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 18);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 19);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (1, 20);

-- RECRUITER role
-- meeting access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 1);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 2);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 3);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 4);
-- job post access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 5);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 6);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 7);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 8);
-- resume access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 10);
-- application access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 13);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 14);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 15);
-- tag access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 17);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 18);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 19);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (2, 20);

-- INTERVIEWER role
-- meeting access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (3, 2);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (3, 3);
-- job post access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (3, 6);
-- resume access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (3, 10);
-- application access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (3, 14);
-- tag access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (3, 18);

-- CANDIDATE role
-- meeting access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 2);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 3);
-- job post access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 6);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 7);
-- resume access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 9);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 10);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 11);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 12);
-- application access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 14);
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 15);
-- tag access levels
INSERT INTO roles_permissions(role_id, permission_id) VALUES (4, 18);