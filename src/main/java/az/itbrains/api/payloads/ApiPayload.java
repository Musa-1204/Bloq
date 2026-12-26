package az.itbrains.api.payloads;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiPayload<T> {

    boolean success;
    String message;
    T data;

    public ApiPayload(boolean success, T data) {
        this.success = success;
        this.data = data;
    }

    public ApiPayload(boolean success, String message) {
        this.message = message;
        this.success = success;
        this.data = null;
    }


}
