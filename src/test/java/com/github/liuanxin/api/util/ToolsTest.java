package com.github.liuanxin.api.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ToolsTest {

    static class OrderedSample {
        private String payNo = "P1";
        private String cpOrderNo = "C1";
        private Long uid = 1L;
        private String zoneId = "s1";
        private String roleId = "r1";
        private Integer amount = 99;

        public String getPayNo() {
            return payNo;
        }

        public String getCpOrderNo() {
            return cpOrderNo;
        }

        public Long getUid() {
            return uid;
        }

        public String getZoneId() {
            return zoneId;
        }

        public String getRoleId() {
            return roleId;
        }

        public Integer getAmount() {
            return amount;
        }
    }

    @Test
    void toJsonAndPrettyJsonShouldKeepFieldDeclarationOrder() {
        String json = Tools.toJson(new OrderedSample());
        assertFieldOrder(json);

        String pretty = Tools.toPrettyJson(json);
        assertFieldOrder(pretty);
    }

    private void assertFieldOrder(String text) {
        int i1 = text.indexOf("\"payNo\"");
        int i2 = text.indexOf("\"cpOrderNo\"");
        int i3 = text.indexOf("\"uid\"");
        int i4 = text.indexOf("\"zoneId\"");
        int i5 = text.indexOf("\"roleId\"");
        int i6 = text.indexOf("\"amount\"");
        assertTrue(i1 >= 0 && i1 < i2 && i2 < i3 && i3 < i4 && i4 < i5 && i5 < i6,
                "字段顺序被重排: " + text);
    }
}
