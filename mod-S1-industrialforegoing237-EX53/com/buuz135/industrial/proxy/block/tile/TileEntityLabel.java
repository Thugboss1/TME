// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.tile;

import java.util.function.Function;
import net.minecraft.nbt.NBTTagCompound;
import java.text.DecimalFormat;

public class TileEntityLabel extends TileBase
{
    private static DecimalFormat formatterWithUnits;
    private FormatType formatType;
    
    public TileEntityLabel() {
        this.formatType = FormatType.STACKS;
    }
    
    public static String getFormatedBigNumber(final int number) {
        if (number >= 1000000000) {
            final float numb = number / 1.0E9f;
            return TileEntityLabel.formatterWithUnits.format(numb) + "B";
        }
        if (number >= 1000000) {
            float numb = number / 1000000.0f;
            if (number > 100000000) {
                numb = (float)Math.round(numb);
            }
            return TileEntityLabel.formatterWithUnits.format(numb) + "M";
        }
        if (number >= 1000) {
            float numb = number / 1000.0f;
            if (number > 100000) {
                numb = (float)Math.round(numb);
            }
            return TileEntityLabel.formatterWithUnits.format(numb) + "K";
        }
        return String.valueOf(number);
    }
    
    public FormatType getFormatType() {
        return this.formatType;
    }
    
    public void setFormatType(final FormatType formatType) {
        this.formatType = formatType;
        this.field_145850_b.func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(this.func_174877_v()), this.func_145831_w().func_180495_p(this.func_174877_v()), 3);
        this.func_70296_d();
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        this.formatType = FormatType.valueOf(compound.func_74779_i("Format"));
        super.func_145839_a(compound);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound compound) {
        compound = super.func_189515_b(compound);
        compound.func_74778_a("Format", this.formatType.name());
        return compound;
    }
    
    static {
        TileEntityLabel.formatterWithUnits = new DecimalFormat("####0.#");
    }
    
    public enum FormatType
    {
        STACKS(integer -> {
            String string;
            if (integer == 0) {
                string = "0";
            }
            else {
                final StringBuilder sb = new StringBuilder();
                String string2;
                if (integer >= 64) {
                    string2 = TileEntityLabel.getFormatedBigNumber(integer / 64) + " x64";
                }
                else {
                    string2 = "";
                }
                string = sb.append(string2).append((integer >= 64 && integer % 64 != 0) ? " + " : "").append((integer % 64 != 0) ? Integer.valueOf(integer % 64) : "").toString();
            }
            return string;
        }), 
        MILL(TileEntityLabel::getFormatedBigNumber), 
        FLUID(integer -> TileEntityLabel.getFormatedBigNumber(integer / 1000) + " b");
        
        private final Function<Integer, String> format;
        
        private FormatType(final Function<Integer, String> format) {
            this.format = format;
        }
        
        public Function<Integer, String> getFormat() {
            return this.format;
        }
    }
}
