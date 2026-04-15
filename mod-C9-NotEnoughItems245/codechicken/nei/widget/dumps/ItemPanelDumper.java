// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget.dumps;

import net.minecraft.util.text.ITextComponent;
import java.io.PrintWriter;
import java.io.OutputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileOutputStream;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.config.Option;
import codechicken.nei.gui.GuiItemIconDumper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextComponentTranslation;
import java.io.File;
import codechicken.nei.util.NEIClientUtils;
import codechicken.lib.vec.Rectangle4i;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import codechicken.nei.util.helper.GuiHelper;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import codechicken.nei.widget.ItemPanel;
import java.util.LinkedList;

public class ItemPanelDumper extends DataDumper
{
    private static int[] resolutions;
    
    public ItemPanelDumper(final String name) {
        super(name);
    }
    
    @Override
    public String[] header() {
        return new String[] { "Item Name", "Item ID", "Item meta", "Has NBT", "Display Name" };
    }
    
    @Override
    public Iterable<String[]> dump(final int mode) {
        final LinkedList<String[]> list = new LinkedList<String[]>();
        for (final ItemStack stack : ItemPanel.items) {
            list.add(new String[] { ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString(), Integer.toString(Item.func_150891_b(stack.func_77973_b())), Integer.toString(InventoryUtils.actualDamage(stack)), (stack.func_77978_p() == null) ? "false" : "true", TextFormatting.func_110646_a(GuiHelper.itemDisplayNameShort(stack)) });
        }
        return list;
    }
    
    @Override
    public String renderName() {
        return this.translateN(this.name, new Object[0]);
    }
    
    public int getRes() {
        int i = this.renderTag(this.name + ".res").getIntValue(0);
        if (i >= ItemPanelDumper.resolutions.length || i < 0) {
            this.renderTag().setIntValue(i = 0);
        }
        return ItemPanelDumper.resolutions[i];
    }
    
    public Rectangle4i resButtonSize() {
        final int width = 50;
        return new Rectangle4i(this.modeButtonSize().x - width - 6, 0, width, 20);
    }
    
    @Override
    public void draw(final int mousex, final int mousey, final float frame) {
        super.draw(mousex, mousey, frame);
        if (this.getMode() == 3) {
            final int res = this.getRes();
            this.drawButton(mousex, mousey, this.resButtonSize(), res + "x" + res);
        }
    }
    
    @Override
    public void mouseClicked(final int mousex, final int mousey, final int button) {
        if (this.getMode() == 3 && this.resButtonSize().contains(mousex, mousey)) {
            NEIClientUtils.playClickSound();
            this.getTag(this.name + ".res").setIntValue((this.renderTag(this.name + ".res").getIntValue(0) + 1) % ItemPanelDumper.resolutions.length);
        }
        else {
            super.mouseClicked(mousex, mousey, button);
        }
    }
    
    @Override
    public String getFileExtension() {
        switch (this.getMode()) {
            case 0: {
                return ".csv";
            }
            case 1: {
                return ".nbt";
            }
            case 2: {
                return ".json";
            }
            default: {
                return null;
            }
        }
    }
    
    public TextComponentTranslation dumpMessage(final File file) {
        return new TextComponentTranslation(this.namespaced(this.name + ".dumped"), new Object[] { "dumps/" + file.getName() });
    }
    
    @Override
    public String modeButtonText() {
        return this.translateN(this.name + ".mode." + this.getMode(), new Object[0]);
    }
    
    @Override
    public void dumpFile() {
        if (this.getMode() == 3) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiItemIconDumper(this, this.getRes()));
        }
        else {
            super.dumpFile();
        }
    }
    
    @Override
    public void dumpTo(final File file) throws IOException {
        if (this.getMode() == 0) {
            super.dumpTo(file);
        }
        else if (this.getMode() == 1) {
            this.dumpNBT(file);
        }
        else {
            this.dumpJson(file);
        }
    }
    
    public void dumpNBT(final File file) throws IOException {
        final NBTTagList list = new NBTTagList();
        for (final ItemStack stack : ItemPanel.items) {
            list.func_74742_a((NBTBase)stack.func_77955_b(new NBTTagCompound()));
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("list", (NBTBase)list);
        CompressedStreamTools.func_74799_a(tag, (OutputStream)new FileOutputStream(file));
    }
    
    public void dumpJson(final File file) throws IOException {
        final PrintWriter p = new PrintWriter(file);
        for (final ItemStack stack : ItemPanel.items) {
            final NBTTagCompound tag = stack.func_77955_b(new NBTTagCompound());
            tag.func_82580_o("Count");
            p.println(tag);
        }
        p.close();
    }
    
    @Override
    public int modeCount() {
        return 4;
    }
    
    static {
        ItemPanelDumper.resolutions = new int[] { 16, 32, 48, 64, 128, 256, 512 };
    }
}
