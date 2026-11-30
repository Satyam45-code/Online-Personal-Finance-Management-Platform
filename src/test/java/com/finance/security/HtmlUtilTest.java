package com.finance.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HtmlUtilTest {
    @Test
    void escapesHtmlSpecialCharacters() {
        assertEquals("&lt;script&gt;alert(&quot;x&quot;)&lt;/script&gt; &amp; &#x27;test&#x27;",
                HtmlUtil.escape("<script>alert(\"x\")</script> & 'test'"));
    }

    @Test
    void handlesNullValues() {
        assertEquals("", HtmlUtil.escape(null));
    }
}
