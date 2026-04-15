// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import java.io.OutputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import noppes.npcs.CustomNpcs;
import noppes.npcs.controllers.data.Bank;
import java.util.HashMap;

public class BankController
{
    public HashMap<Integer, Bank> banks;
    private String filePath;
    private static BankController instance;
    
    public BankController() {
        this.filePath = "";
        BankController.instance = this;
        this.banks = new HashMap<Integer, Bank>();
        this.loadBanks();
        if (this.banks.isEmpty()) {
            final Bank bank = new Bank();
            bank.id = 0;
            bank.name = "Default Bank";
            for (int i = 0; i < 6; ++i) {
                bank.slotTypes.put(i, 0);
            }
            this.banks.put(bank.id, bank);
        }
    }
    
    public static BankController getInstance() {
        if (newInstance()) {
            BankController.instance = new BankController();
        }
        return BankController.instance;
    }
    
    private static boolean newInstance() {
        if (BankController.instance == null) {
            return true;
        }
        final File file = CustomNpcs.getWorldSaveDirectory();
        return file != null && !BankController.instance.filePath.equals(file.getAbsolutePath());
    }
    
    private void loadBanks() {
        final File saveDir = CustomNpcs.getWorldSaveDirectory();
        if (saveDir == null) {
            return;
        }
        this.filePath = saveDir.getAbsolutePath();
        try {
            final File file = new File(saveDir, "bank.dat");
            if (file.exists()) {
                this.loadBanks(file);
            }
        }
        catch (final Exception e) {
            try {
                final File file2 = new File(saveDir, "bank.dat_old");
                if (file2.exists()) {
                    this.loadBanks(file2);
                }
            }
            catch (final Exception ex) {}
        }
    }
    
    private void loadBanks(final File file) throws IOException {
        this.loadBanks(CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file)));
    }
    
    public void loadBanks(final NBTTagCompound nbttagcompound1) throws IOException {
        final HashMap<Integer, Bank> banks = new HashMap<Integer, Bank>();
        final NBTTagList list = nbttagcompound1.func_150295_c("Data", 10);
        if (list != null) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound nbttagcompound2 = list.func_150305_b(i);
                final Bank bank = new Bank();
                bank.readEntityFromNBT(nbttagcompound2);
                banks.put(bank.id, bank);
            }
        }
        this.banks = banks;
    }
    
    public NBTTagCompound getNBT() {
        final NBTTagList list = new NBTTagList();
        for (final Bank bank : this.banks.values()) {
            final NBTTagCompound nbtfactions = new NBTTagCompound();
            bank.writeEntityToNBT(nbtfactions);
            list.func_74742_a((NBTBase)nbtfactions);
        }
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.func_74782_a("Data", (NBTBase)list);
        return nbttagcompound;
    }
    
    public Bank getBank(final int bankId) {
        final Bank bank = this.banks.get(bankId);
        if (bank != null) {
            return bank;
        }
        return this.banks.values().iterator().next();
    }
    
    public void saveBanks() {
        try {
            final File saveDir = CustomNpcs.getWorldSaveDirectory();
            final File file = new File(saveDir, "bank.dat_new");
            final File file2 = new File(saveDir, "bank.dat_old");
            final File file3 = new File(saveDir, "bank.dat");
            CompressedStreamTools.func_74799_a(this.getNBT(), (OutputStream)new FileOutputStream(file));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            if (file3.exists()) {
                file3.delete();
            }
            file.renameTo(file3);
            if (file.exists()) {
                file.delete();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void saveBank(final Bank bank) {
        if (bank.id < 0) {
            bank.id = this.getUnusedId();
        }
        this.banks.put(bank.id, bank);
        this.saveBanks();
    }
    
    public int getUnusedId() {
        int id;
        for (id = 0; this.banks.containsKey(id); ++id) {}
        return id;
    }
    
    public void removeBank(final int bank) {
        if (bank < 0 || this.banks.size() <= 1) {
            return;
        }
        this.banks.remove(bank);
        this.saveBanks();
    }
}
