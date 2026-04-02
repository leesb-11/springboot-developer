package me.sblee.springdeveloper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
//import

@DataJpaTest // @Transactional
public class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @Sql("/insert-members.sql")
    @Test
    void getAllMembers() {
        // given (준비)

        // when (실행)
        List<Member> members = memberRepository.findAll();

        // then (검증)
        assertThat(members.size()).isEqualTo(3);
    }

    @Sql("/insert-members.sql")
    @Test
    void getMemberById() {
        // given

        // when
        Member member = memberRepository.findById(2L).get();
        //findById(2)에서 2에 오류나는 이유는 literal 2는 자바는 기본적으로 인티제라고 인식한다
        //로타입으로 원하는데 인티제줘서 그럼

        // then
        assertThat(member.getName()).isEqualTo("B");
    }

    @Sql("/insert-members.sql")
    @Test
    void getMemberByName(){ //이 테스트 이름 아무렇게나 지어도 됨
        // given

        // when
        //이름이 'C'인 member 검색: select * from member share name=:name;
        Member member = memberRepository.findByName("C").get();
        // then
        assertThat(member.getId()).isEqualTo(3);
    }

    @DisplayName("레코드 삽입 테스트")
    @Test
    void saveMember() {
        // given
//        Member m = new Member(null, "sblee");
        Member m = new Member( "sblee"); //교수님이 지우신거 1L이엿나, 교수님이 적은거를 null로 고치면됨

        // when : 레코드 삽입  테스트
        // memberRepository.save(m); //교수님이 지우신거
        Member savedMember  = memberRepository.save(m); //교수님이 적어준 방법1
        //새로운 레코드 insert, 이미 있는 레코드 update
        // 1. Member 객체 m에 primary key만 id가 없으면: insert into member(name) values('sblee')
        // 2. Member 객체 m에 primary  eky가 이미 설정되어 있으면:
        //    update member set name = 'sblee' where id=1;
        // save 메서드가 성공하면 삽입된 또는 update된 레코드를 Member 객체로 반환
        // 3. return new Member(부여된 id, "sblee");

        // then
        // optional<Member>
        assertThat(savedMember.getId()).isNotNull(); //교수님이 적어준거 방법1
        // MemnerRepository의 findById() 메서드는
        // 1. select * from member where id = :id
        // 2. return new Optional<Member>(1L, "sblee");
        Long id = savedMember.getId();
        Optional<Member> result = memberRepository.findById(id);
        // select * from member share id = :id
        Member member = result.get();
        String name = member.getName();
        assertThat(name).isEqualTo("sblee");

        assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("sblee");
    }

    @DisplayName("2개의 레코드를 한 번에 삽입하는 테스트")
    @Test
    void saveMembers() {
        // given
        List<Member> members = List.of(new Member("GilDongE"),
                    new Member("DoolyHoit"));

        //when
        memberRepository.saveAll(members);

        // then
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    @Sql("/insert-members.sql")
    @DisplayName("레코드 삭제 테스트")
    @Test
    void deleteAll() {
        // given
        // when
        memberRepository.deleteAll();

        //then
        assertThat(memberRepository.findAll().size()).isZero();
        //findAll하면 멤버객체가 들어있겠지~
    }

    @Sql("/insert-members.sql")
    @DisplayName("Update Test")
    @Test
    void update() {
        // given
        Member member = memberRepository.findById(2L)
        // when
        memberRepository.deleteAll();
        // then
        assertThat(memberRepository.findAll().size()).isZero();
    }


        void update() {
            // given
            Member member = memberRepository.findById(2L).get();
            // when
            member.changeName("sblee");
//            memberRepository.save(member);
            //insert할 때도 save쓰고 이래서 헷갈림
            //then
            assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("sblee");

    }
}
