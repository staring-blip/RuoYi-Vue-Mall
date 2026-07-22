-- �޸���¼����չ�����ֶ� + ���� admin ���� + ������֤��
USE ry;

-- �����й��̻ᵼ�� BCrypt(60λ)���ضϣ���¼��Զʧ��
ALTER TABLE sys_user MODIFY COLUMN password varchar(100) DEFAULT '' COMMENT '����';

UPDATE sys_config
SET config_value = 'true'
WHERE config_key = 'sys.account.captchaEnabled';

UPDATE sys_user
SET password = '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2',
    status = '0'
WHERE user_name = 'admin';
