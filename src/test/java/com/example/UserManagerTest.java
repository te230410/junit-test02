package com.example;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.Test;
/**
 * Unit test for simple App.
 */
public class UserManagerTest {
    /**
     * Rigorous Test :-)
     */

    @Test
    public void 正常系_UserManagerインスタンス同一()  {
       Object inst1 = UserManager.getInstance();
       Object inst2 = UserManager.getInstance();
       Object inst3 = UserManager.getInstance();
       assertThat(UserManager.getInstance()).isSameAs(inst1);
       assertThat(UserManager.getInstance()).isSameAs(inst2);
       assertThat(UserManager.getInstance()).isSameAs(inst3);
    }

    @Test
    public void 正常系_userList登録参照() {
        User user = new User("ユーザー管理コード１");
        user.setName("東北太郎");
        user.setAge(20);
        UserManager.getInstance().setUserToList(user);
        assertThat(UserManager.getInstance().getUserList().contains(user));
    }

    @Test
    public void 正常系_userMap登録参照() {
        User user = new User("ユーザー管理コード１");
        user.setName("東北太郎");
        user.setAge(20);
        UserManager.getInstance().setUserToMap(user);
        assertThat(UserManager.getInstance().getUserMap().containsValue(user));
    }

    @Test
    public void 正常系_User全削除() {
        User user = new User("ユーザー管理コード１");
        user.setName("東北太郎");
        user.setAge(20);
        UserManager.getInstance().setUserToList(user);
        UserManager.getInstance().setUserToMap(user);
        UserManager.getInstance().deleteAllUser();
        assertThat(UserManager.getInstance().getUserList().isEmpty());
        assertThat(UserManager.getInstance().getUserMap().isEmpty());
    }

    @Test
    public void 正常系_code指定user削除() {
        User user = new User("");
        user.setCode ("ユーザー管理コード１");
        user.setName("東北太郎");
        user.setAge(20);
        UserManager.getInstance().setUserToList(user);
        UserManager.getInstance().setUserToMap(user);
        UserManager.getInstance().deleteUser(user.getCode());
        assertThat(UserManager.getInstance().getUserList().isEmpty());
        assertThat(UserManager.getInstance().getUserMap().isEmpty());
    }

    @Test
    public void 異常系_code指定user削除残存() {
        User user1 = new User("ユーザー管理コード１");

        UserManager.getInstance().setUserToList(user1);
        UserManager.getInstance().setUserToList(user1);
        UserManager.getInstance().setUserToMap(user1);

        UserManager.getInstance().deleteUser(user1.getCode());
        if ( UserManager.getInstance().getUserMap().containsKey(user1.getCode()) ) {
             UserManager.getInstance().deleteUser(user1.getCode());
        }

        assertThat(UserManager.getInstance().getUserList()).isNotEmpty();
    }

}
