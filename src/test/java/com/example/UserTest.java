package com.example;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class UserTest {

    User user = new User("");
    @Test
    void 正常系_ユーザー管理コード登録参照() {
        user.setCode("ユーザー管理コード１");
        String actual = user.getCode();
        assertThat(actual).isEqualTo("ユーザー管理コード１");
    }

    @Test
    void 正常系_名前登録参照() {
        user.setName("東北太郎");
        String actual = user.getName();
        assertThat(actual).isEqualTo("東北太郎");
    }

    @Test
    void 正常系_年齢登録参照() {
        user.setAge(20);
        int actual = user.getAge();
        assertThat(actual).isEqualTo(20);
    }

    @Test
    void 異常系_範囲外年齢登録() {
        user.setAge(200);
        int actual = user.getAge();
        assertThat(actual).isEqualTo(-1);
    }

    @Test
    void 異常系_範囲外年齢出力() {
    int actual = user.getAge();
    user.setAge(20);
      
    assertThat(actual).isEqualTo(-1);
}
}