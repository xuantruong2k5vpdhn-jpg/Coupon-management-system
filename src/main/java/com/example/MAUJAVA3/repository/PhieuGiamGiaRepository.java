package com.example.MAUJAVA3.repository;

import com.example.MAUJAVA3.entity.PhieuGiamGiaRequest;
import com.example.MAUJAVA3.entity.PhieuGiamGiaRespone;
import com.example.MAUJAVA3.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PhieuGiamGiaRepository {
    public List<PhieuGiamGiaRespone> getAll(){
        List<PhieuGiamGiaRespone> listPGG =  new ArrayList<>();
        String sql = "SELECT [id]\n" +
                "      ,[ma]\n" +
                "      ,[ten]\n" +
                "      ,[so_luong]\n" +
                "      ,[loai_giam]\n" +
                "  FROM [dbo].[phieu_giam_gia]";
        try(Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ){
            while (rs.next()){
                PhieuGiamGiaRespone pgg = new PhieuGiamGiaRespone(
                        rs.getInt("id"),
                        rs.getString("ma"),
                        rs.getString("ten"),
                        rs.getInt("so_luong"),
                        rs.getString("loai_giam")
                );
                listPGG.add(pgg);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return listPGG;
    }
    public void update(PhieuGiamGiaRequest pgg){
        String sql = "UPDATE [dbo].[phieu_giam_gia]\n" +
                "   SET [ma] = ?,\n" +
                "\t   [ten] = ?,\n" +
                "\t   [so_luong] = ?,\n" +
                "\t   [loai_giam] = ?\n" +
                " WHERE id = ?";
        try(Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1,pgg.getMa());
            ps.setString(2,pgg.getTen());
            ps.setInt(3,pgg.getSoLuong());
            ps.setString(4,pgg.getLoaiGiam());
            ps.setInt(5,pgg.getId());
            ps.execute();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public PhieuGiamGiaRespone findByID(Integer id){
        String sql = "select * from phieu_giam_gia where id = ?";
        try(Connection con = DBConnect.getConnection();
            PreparedStatement ps = con .prepareStatement(sql);
            ){

            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return new PhieuGiamGiaRespone(
                    rs.getInt("id"),
                    rs.getString("ma"),
                    rs.getString("ten"),
                    rs.getInt("so_luong"),
                    rs.getString("loai_giam")
            );

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
       return null;
    }
    public List<PhieuGiamGiaRespone> timKiem(String loaiGiam){
        List<PhieuGiamGiaRespone> listPGG =  new ArrayList<>();
        String sql = "SELECT [id]\n" +
                "      ,[ma]\n" +
                "      ,[ten]\n" +
                "      ,[so_luong]\n" +
                "      ,[loai_giam]\n" +
                "  FROM [dbo].[phieu_giam_gia] where loai_giam like ?";
        try(Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ){
            ps.setString(1, "%" + loaiGiam + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                PhieuGiamGiaRespone pgg = new PhieuGiamGiaRespone(
                        rs.getInt("id"),
                        rs.getString("ma"),
                        rs.getString("ten"),
                        rs.getInt("so_luong"),
                        rs.getString("loai_giam")
                );
                listPGG.add(pgg);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return listPGG;
    }
}
