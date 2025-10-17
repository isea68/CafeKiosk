package service;

import java.util.ArrayList;
import dao.MenuDAO;
import dto.MenuDTO;

public class MenuService {
	MenuDAO menudao = new MenuDAO();
	
	// 硫붾돱 �벑濡앹떆 以묐났泥댄겕 �꽌鍮꾩뒪
	public MenuDTO add(MenuDTO menudto) {
		MenuDTO ww = menudao.selectOne(menudto.getName());
		if (ww == null) {
			menudao.insert(menudto);  // �씤�옄媛믪� �엳�뼱�빞 �븯吏�留� 由ы꽩媛믪� �븘�슂�뾾�쓬
			//insert into menu values (,)
		} else {
			System.out.println("�엯�젰�븳 硫붾돱�뒗 �씠誘� �엳�뒿�땲�떎.");
		}
		return ww;
	}
	// 硫붾돱 �쟾泥대낫湲� �꽌鍮꾩뒪
	public ArrayList<MenuDTO> allSelect() {
		// �쟾泥� �뒠�뵆�쓣 �븯�굹�뵫 異쒕젰
		ArrayList<MenuDTO> menuDTOs = menudao.selectAll();
		//System.out.println(mm.toString());
		return menuDTOs;
	}
	// 硫붾돱瑜� �씠由꾩쑝濡� 寃��깋 �꽌鍮꾩뒪
	public MenuDTO search(String name) {
		MenuDTO ww = menudao.selectOne(name);
		return ww;
	}
	// 硫붾돱紐낃낵 媛�寃⑹쓣 �닔�젙�븯�뒗 �꽌鍮꾩뒪
	public void update(String originalName, MenuDTO updated) {
		menudao.update(originalName, updated);
	}
	// 硫붾돱瑜� �궘�젣�븯�뒗 �꽌鍮꾩뒪
	public void delete(String name) {
		menudao.delete(name);
	}
}
