package br.com.application.comment;

import io.quarkus.test.InjectMock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import javax.inject.Inject;

import static org.junit.jupiter.api.Assertions.*;

class DefaultRegisterNewCommentTest {

//    @InjectMOcks
//    DefaultRegisterNewComment defaultRegisterNewComment;

    @Test
    void whenNotRegisterNewComment_ThenCommentIsInvalid() {

        var input = new RegistrerNewCommentCommand(null, null);
//        var output = defaultRegisterNewComment.execute(input);
//        assertNotNull(output);
    }
}