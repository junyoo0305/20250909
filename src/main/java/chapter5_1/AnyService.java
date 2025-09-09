package chapter5_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AnyService {
	
	@Autowired	// 자동으로 의존을 주입 시켜줌
	private MemberDao memberDao;
	
	public void listAll() {
		memberDao.select();
	}
}
