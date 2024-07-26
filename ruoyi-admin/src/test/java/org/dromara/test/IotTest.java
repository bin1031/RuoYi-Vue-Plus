package org.dromara.test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.thingsboard.rest.client.RestClient;
import org.thingsboard.server.common.data.Device;
import org.thingsboard.server.common.data.id.DeviceId;

import java.util.Optional;
import java.util.UUID;

/**
 * 断言单元测试案例
 *
 * @author Lion Li
 */
@DisplayName("断言单元测试案例")
public class IotTest {

    @DisplayName("测试 assertEquals 方法")
    @Test
    public void testAssertEquals() {
        // ThingsBoard REST API URL
        String url = "http://118.89.86.111:8080/";

// Default Tenant Administrator credentials
        String username = "tenant@thingsboard.org";
        String password = "tenant";

// Creating new rest client and auth with credentials
        RestClient client = new RestClient(url);
        client.login(username, password);

// Get information of current logged in user and print it
        client.getUser().ifPresent(System.out::println);
        DeviceId deviceId = new DeviceId(UUID.fromString("4cd72020-2b11-11ef-890f-e7ba493dc999"));
        Optional<Device> deviceById = client.getDeviceById(deviceId);

        Assertions.assertTrue(deviceById.isPresent());

// Perform logout of current user and close the client
        client.logout();
        client.close();
    }


}
