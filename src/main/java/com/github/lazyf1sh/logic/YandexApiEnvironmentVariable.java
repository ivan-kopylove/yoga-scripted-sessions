package com.github.lazyf1sh.logic;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * All these items are available in yandex console.
 * <p>
 * Referred by the same names in yandex console.
 * <p>
 * No need to add screenshots or detailed instructions.
 */
public enum YandexApiEnvironmentVariable
{


    YC_API_FOLDER_ID,
    YANDEX_CLOUD_SERVICE_ACCOUNT_ID,
    YANDEX_CLOUD_AUTHORIZED_KEY_ID;

    private static final Logger LOGGER = LoggerFactory.getLogger(YandexApiEnvironmentVariable.class);

    /**
     * Referred the same way in yandex cloud console - 'an authorized key'.
     */
    public static final String YC_API_AUTHORIZED_KEY = "yandex-api-authorized.private_key";
    public static final String YC_IAM_TOKEN_SOURCE   = "https://iam.api.cloud.yandex.net/iam/v1/tokens";

    public static void envsShouldNotBeBlank()
    {
        for (YandexApiEnvironmentVariable value : YandexApiEnvironmentVariable.values())
        {
            if(StringUtils.isBlank(System.getenv(value.name())))
            {
                String msg = "%s should not be blank".formatted(value.name());
                LOGGER.info(msg);
                throw new RuntimeException(msg);
            }
        }

    }
}
