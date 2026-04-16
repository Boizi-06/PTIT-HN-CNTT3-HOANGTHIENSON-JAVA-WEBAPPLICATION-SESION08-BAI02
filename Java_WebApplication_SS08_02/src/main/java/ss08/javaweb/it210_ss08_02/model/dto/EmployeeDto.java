package ss08.javaweb.it210_ss08_02.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDto {
    @NotBlank(message = "Khong duoc de trong")
    private String id;
    @NotBlank(message = "Khong duoc de trong")
    private String name;
    @NotNull(message = "Tuoi khong duoc de trong")
    @Min(value = 18, message = "Tuổi phải >= 18")
    private Integer age;

    public EmployeeDto() {
    }

    public EmployeeDto(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}