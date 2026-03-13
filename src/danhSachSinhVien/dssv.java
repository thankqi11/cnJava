package danhSachSinhVien;

import java.util.Date;

public class dssv {
	private int masv;
	private String hoten;
	private Date ngaysinh;
	private String nganh;
	private String lop;
	private float Diemtb;
	
	public int getMasv() {
		return masv;
	}
	public void setMasv(int masv) {
		this.masv = masv;
	}
	public String getHoten() {
		return hoten;
	}
	public void setHoten(String hoten) {
		this.hoten = hoten;
	}
	public Date getNgaysinh() {
		return ngaysinh;
	}
	public void setNgaysinh(Date ngaysinh) {
		this.ngaysinh = ngaysinh;
	}
	public String getNganh() {
		return nganh;
	}
	public void setNganh(String nganh) {
		this.nganh = nganh;
	}
	public String getLop() {
		return lop;
	}
	public void setLop(String lop) {
		this.lop = lop;
	}
	public float getDiemtb() {
		return Diemtb;
	}
	public void setDiemtb(float diemtb) {
		Diemtb = diemtb;
	}
	
	public dssv(int masv, String hoten, Date ngaysinh, String nganh, String lop, float diemtb) {
		super();
		this.masv = masv;
		this.hoten = hoten;
		this.ngaysinh = ngaysinh;
		this.nganh = nganh;
		this.lop = lop;
		Diemtb = diemtb;
	}
}
