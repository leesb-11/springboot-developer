package me.sblee.springdeveloper;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
@Entity
//member class는 jpa entity 클래스로 만들어라
// 멤버라는 클래스 구조 그대로 데이터베이스 테이블이 만들어진다
// 이 구조를 그대로 반영한 데이터베이스 테이블을 그대로 만들어준다 그래서 따로 만들어줄 필요가 없다는 것~

public class Member {
//        //원래는 만들어줘야되는거자나
//        public Member(Long id, String name) {
//            this.id = id;
//            this.name = name;
//            //얘가 자동으로 넣어줘서 그런것이다~
//        }
        @Id  //자동으로 생성해라 내가 1번 2번 이렇게 안 해줄거얌
        @GeneratedValue(strategy = GenerationType.IDENTITY) //generate값이 identity면 autoincreament 자동으로 1 증가하는 값으로 분류해라
        @Column(name = "id", updatable = false)
        private Long id;
        @Column(name = "name", nullable = false)
        private String name;

//      어노테이션 안 썼으면 이거는 내가 만들어줘야됐는데 자동으로 생성돼서 패스
//        protected Member() {}
//        public Member(Long id, String name) {this.id = id}
        public void changeName(String name) {
                this.name=name;
        }

        public Member(String name) { this.name = name; }
}

