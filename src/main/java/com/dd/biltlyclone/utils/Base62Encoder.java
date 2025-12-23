package com.dd.biltlyclone.utils;

import io.seruco.encoding.base62.Base62;
import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;

@Component
public class Base62Encoder {
    private static final Base62 BASE62 = Base62.createInstance();

    public String encode(long value){
        byte[] bytes = ByteBuffer.allocate(Long.BYTES)
                .putLong(value)
                .array();

        byte[] encoded = BASE62.encode(bytes);
        return new String(encoded);
    }
}
