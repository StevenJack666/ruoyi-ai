package org.ruoyi.common.encrypt.utils;

import cn.hutool.core.util.StrUtil;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.iv.NoIvGenerator;

/**
 * jasypt 密文生成工具（PBEWithMD5AndDES 对称加密）
 * <p>
 * 用法：运行 main，入参为明文密码，输出可直接写入 yml 的 ENC(密文)
 * 示例：java org.ruoyi.common.encrypt.utils.JasyptEncryptGenerator Qzhang450000 123456
 * <p>
 * 加密密钥、算法必须与 application.yml 中 jasypt.encryptor 配置保持一致：
 * <pre>
 * jasypt:
 *   encryptor:
 *     password: Q1w2e3r4t5y6u7i8
 *     algorithm: PBEWithMD5AndDES
 *     iv-generator-classname: org.jasypt.iv.NoIvGenerator
 * </pre>
 * 密钥可通过 -Djasypt.encryptor.password=xxx 或环境变量 JASYPT_ENCRYPTOR_PASSWORD 覆盖。
 */
public class JasyptEncryptGenerator {

    /**
     * 默认密钥，需与 application.yml 中 jasypt.encryptor.password 保持一致
     */
    private static final String DEFAULT_PASSWORD = "Q1w2e3r4t5y6u7i8";
    private static final String ALGORITHM = "PBEWithMD5AndDES";
    private static final int KEY_OBTENTION_ITERATIONS = 1000;
    private static final String ENC_PREFIX = "ENC(";
    private static final String ENC_SUFFIX = ")";

    /**
     * 加密明文密码，返回 ENC(密文) 格式，可直接粘贴到 yml 配置
     *
     * @param plainText 明文密码
     * @return ENC(密文)
     */
    public static String encryptToEnc(String plainText) {
        return ENC_PREFIX + encrypt(plainText) + ENC_SUFFIX;
    }

    /**
     * 加密明文密码，返回原始密文
     *
     * @param plainText 明文密码
     * @return 密文
     */
    public static String encrypt(String plainText) {
        return encryptor().encrypt(plainText);
    }

    /**
     * 解密 ENC(密文) 或原始密文，用于校验
     *
     * @param cipherText 密文
     * @return 明文
     */
    public static String decrypt(String cipherText) {
        String value = cipherText;
        if (value.startsWith(ENC_PREFIX) && value.endsWith(ENC_SUFFIX)) {
            value = value.substring(ENC_PREFIX.length(), value.length() - ENC_SUFFIX.length());
        }
        return encryptor().decrypt(value);
    }

    private static StandardPBEStringEncryptor encryptor() {
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(resolvePassword());
        encryptor.setAlgorithm(ALGORITHM);
        // PBEWithMD5AndDES 不使用 IV，必须与 yml 里的 NoIvGenerator 一致
        encryptor.setIvGenerator(new NoIvGenerator());
        encryptor.setKeyObtentionIterations(KEY_OBTENTION_ITERATIONS);
        return encryptor;
    }

    private static String resolvePassword() {
        String password = System.getProperty("jasypt.encryptor.password");
        if (StrUtil.isBlank(password)) {
            password = System.getenv("JASYPT_ENCRYPTOR_PASSWORD");
        }
        return StrUtil.isBlank(password) ? DEFAULT_PASSWORD : password;
    }
}
