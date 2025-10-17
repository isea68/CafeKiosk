package service;

import java.util.ArrayList;

import dao.GuestDAO;
import dto.GuestDTO;

public class MemberService {
    GuestDAO guestDAO;

    public MemberService() {
        guestDAO = new GuestDAO();
    }

    public ArrayList<GuestDTO> selectAllMember(){
        return guestDAO.selectAll();
    }

    public void addOneMember(GuestDTO guestDTO){
        guestDAO.insert(guestDTO);
    }

    public void updateOneMember(GuestDTO guestDTO, String oldTelNo) {
        guestDAO.update(guestDTO, oldTelNo);
    }

    public void deleteOneMember(GuestDTO guestDTO){
        guestDAO.delete(guestDTO.getTelNo());
    }
}