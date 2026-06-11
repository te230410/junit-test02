package com.example;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
/**
 * Unit test for simple App.
 */
public class UserManagerTest {
    /**
     * Rigorous Test :-)
     */

    @Test
    void 正常系_MapList初期生成() {
        assertThat(UserManager.getInstance().getUserList()).isNotNull();
        assertThat(UserManager.getInstance().getUserMap()).isNotNull();    
    }

    @Test
    void 正常系_List登録順序保持() {
        User user1 = new User("");
        user1.setCode("ユーザー管理コード１");
        user1.setName("東北太郎");
        user1.setAge(20);

        User user2 = new User("");
        user2.setCode("ユーザー管理コード2");
        user2.setName("関東太郎");
        user2.setAge(25);

        UserManager.getInstance().setUserToList(user1);
        UserManager.getInstance().setUserToList(user2);

        assertThat(UserManager.getInstance().getUserList()).containsExactly(user1,user2);
    }

    @Test
    void 正常系_Mapキー確認() {
        User user1 = new User("");
        user1.setCode("ユーザー管理コード１");
        user1.setName("東北太郎");
        user1.setAge(20);

        User user2 = new User("");
        user2.setCode("ユーザー管理コード2");
        user2.setName("関東太郎");
        user2.setAge(25);

        UserManager.getInstance().setUserToMap(user1);
        UserManager.getInstance().setUserToMap(user2);

        assertThat(UserManager.getInstance().getUserMap())
                    .containsEntry(user1.getCode(), user1)
                    .containsEntry(user2.getCode(), user2);
    }

}
