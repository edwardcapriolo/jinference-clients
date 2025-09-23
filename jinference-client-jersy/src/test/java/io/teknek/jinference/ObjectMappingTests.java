package io.teknek.jinference;

import io.teknek.jinference.model.ChatCompletionResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ObjectMappingTests {
    @Test
    void testFromOAIDocs() throws IOException {
        // payload was captured from here https://platform.openai.com/docs/api-reference/responses/create
        ChatCompletionResponse input = JSON.getDefault()
                .getContext(ChatCompletionResponse.class).readValue(new File("src/test/resources/ChatCompletionResponse.json"), ChatCompletionResponse.class);
        assertEquals("gpt-4.1-2025-04-14", input.getModel());
        assertEquals("stop", input.getChoices().get(0).getFinishReason());
    }
}
