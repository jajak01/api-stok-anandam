package com.stok.anandam.store.dto;

import com.stok.anandam.store.core.postgres.model.StatusPembayaran;
import com.stok.anandam.store.core.postgres.model.StatusServis;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UpdateStatusServisRequest {
    private StatusServis statusBaru;
    private String kondisiServis;
    private String ketTindakan; 
    private Long teknisiId; 
    private Long penyerahId;   
    private String pengambilNama;    
    private String durasiGaransi;     
    private LocalDate tglDitangani;
    private BigDecimal estimasiBiaya;
    private BigDecimal biayaFinal;
    private BigDecimal modalSparepart;
    private StatusPembayaran statusBayar;
    private LocalDate tglJatuhTempo;
    private LocalDate tglAmbil;
    private String catatanPublikLog;
    private String modelSeriBaru;
    /**
     * No. Nota Supplier (nomor nota servis barang di distributor).
     * Wajib diisi ketika statusBaru == KLAIM_SUDAH_DIKIRIM (barang sudah dikirim klaim
     * ke distributor); divalidasi juga di service layer. Opsional untuk status lain.
     */
    private String noNotaSupplier;
}