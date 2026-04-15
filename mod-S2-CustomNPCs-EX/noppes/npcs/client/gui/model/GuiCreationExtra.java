// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.model;

import java.lang.reflect.Method;
import noppes.npcs.client.gui.util.GuiButtonBiDirectional;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcButtonYesNo;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.entity.EntityFakeLiving;
import net.minecraft.client.renderer.entity.NPCRendererHelper;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.Entity;
import noppes.npcs.controllers.PixelmonHelper;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiScreen;
import java.util.HashMap;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.Map;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import noppes.npcs.client.gui.util.ICustomScrollListener;

public class GuiCreationExtra extends GuiCreationScreenInterface implements ICustomScrollListener
{
    private final String[] ignoredTags;
    private final String[] booleanTags;
    private GuiCustomScroll scroll;
    private Map<String, GuiType> data;
    private GuiType selected;
    
    public GuiCreationExtra(final EntityNPCInterface npc) {
        super(npc);
        this.ignoredTags = new String[] { "CanBreakDoors", "Bred", "PlayerCreated", "HasReproduced" };
        this.booleanTags = new String[0];
        this.data = new HashMap<String, GuiType>();
        this.active = 2;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.entity == null) {
            this.openGui(new GuiCreationParts(this.npc));
            return;
        }
        if (this.scroll == null) {
            this.data = this.getData(this.entity);
            this.scroll = new GuiCustomScroll(this, 0);
            final List<String> list = new ArrayList<String>(this.data.keySet());
            this.scroll.setList(list);
            if (list.isEmpty()) {
                return;
            }
            this.scroll.setSelected(list.get(0));
        }
        this.selected = this.data.get(this.scroll.getSelected());
        if (this.selected == null) {
            return;
        }
        this.scroll.guiLeft = this.guiLeft;
        this.scroll.guiTop = this.guiTop + 46;
        this.scroll.setSize(100, this.ySize - 74);
        this.addScroll(this.scroll);
        this.selected.initGui();
    }
    
    public Map<String, GuiType> getData(final EntityLivingBase entity) {
        final Map<String, GuiType> data = new HashMap<String, GuiType>();
        final NBTTagCompound compound = this.getExtras(entity);
        final Set<String> keys = compound.func_150296_c();
        for (final String name : keys) {
            if (this.isIgnored(name)) {
                continue;
            }
            final NBTBase base = compound.func_74781_a(name);
            if (name.equals("Age")) {
                data.put("Child", new GuiTypeBoolean("Child", entity.func_70631_g_()));
            }
            else if (name.equals("Color") && base.func_74732_a() == 1) {
                data.put("Color", new GuiTypeByte("Color", compound.func_74771_c("Color")));
            }
            else {
                if (base.func_74732_a() != 1) {
                    continue;
                }
                byte b = ((NBTTagByte)base).func_150290_f();
                if (b != 0 && b != 1) {
                    continue;
                }
                if (this.playerdata.extra.func_74764_b(name)) {
                    b = this.playerdata.extra.func_74771_c(name);
                }
                data.put(name, new GuiTypeBoolean(name, b == 1));
            }
        }
        if (PixelmonHelper.isPixelmon((Entity)entity)) {
            data.put("Model", new GuiTypePixelmon("Model"));
        }
        if (EntityList.func_75621_b((Entity)entity).equals("tgvstyle.Dog")) {
            data.put("Breed", new GuiTypeDoggyStyle("Breed"));
        }
        return data;
    }
    
    private boolean isIgnored(final String tag) {
        for (final String s : this.ignoredTags) {
            if (s.equals(tag)) {
                return true;
            }
        }
        return false;
    }
    
    private void updateTexture() {
        final EntityLivingBase entity = this.playerdata.getEntity(this.npc);
        final RenderLivingBase render = (RenderLivingBase)this.field_146297_k.func_175598_ae().func_78713_a((Entity)entity);
        this.npc.display.setSkinTexture(NPCRendererHelper.getTexture(render, (Entity)entity));
    }
    
    private NBTTagCompound getExtras(final EntityLivingBase entity) {
        final NBTTagCompound fake = new NBTTagCompound();
        new EntityFakeLiving(entity.field_70170_p).func_70014_b(fake);
        final NBTTagCompound compound = new NBTTagCompound();
        try {
            entity.func_70014_b(compound);
        }
        catch (final Throwable t) {}
        final Set<String> keys = fake.func_150296_c();
        for (final String name : keys) {
            compound.func_82580_o(name);
        }
        return compound;
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        if (scroll.id == 0) {
            this.func_73866_w_();
        }
        else if (this.selected != null) {
            this.selected.scrollClicked(i, j, k, scroll);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) {
        super.func_146284_a(btn);
        if (this.selected != null) {
            this.selected.actionPerformed(btn);
        }
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
    }
    
    abstract class GuiType
    {
        public String name;
        
        public GuiType(final String name) {
            this.name = name;
        }
        
        public void initGui() {
        }
        
        public void actionPerformed(final GuiButton button) {
        }
        
        public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        }
    }
    
    class GuiTypeBoolean extends GuiType
    {
        private boolean bo;
        
        public GuiTypeBoolean(final String name, final boolean bo) {
            super(name);
            this.bo = bo;
        }
        
        @Override
        public void initGui() {
            GuiCreationExtra.this.addButton(new GuiNpcButtonYesNo(11, GuiCreationExtra.this.guiLeft + 120, GuiCreationExtra.this.guiTop + 50, 60, 20, this.bo));
        }
        
        @Override
        public void actionPerformed(final GuiButton button) {
            if (button.field_146127_k != 11) {
                return;
            }
            this.bo = ((GuiNpcButtonYesNo)button).getBoolean();
            if (this.name.equals("Child")) {
                GuiCreationExtra.this.playerdata.extra.func_74768_a("Age", this.bo ? -24000 : 0);
                GuiCreationExtra.this.playerdata.clearEntity();
            }
            else {
                GuiCreationExtra.this.playerdata.extra.func_74757_a(this.name, this.bo);
                GuiCreationExtra.this.playerdata.clearEntity();
                GuiCreationExtra.this.updateTexture();
            }
        }
    }
    
    class GuiTypeByte extends GuiType
    {
        private byte b;
        
        public GuiTypeByte(final String name, final byte b) {
            super(name);
            this.b = b;
        }
        
        @Override
        public void initGui() {
            GuiCreationExtra.this.addButton(new GuiButtonBiDirectional(11, GuiCreationExtra.this.guiLeft + 120, GuiCreationExtra.this.guiTop + 45, 50, 20, new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15" }, this.b));
        }
        
        @Override
        public void actionPerformed(final GuiButton button) {
            if (button.field_146127_k != 11) {
                return;
            }
            GuiCreationExtra.this.playerdata.extra.func_74774_a(this.name, (byte)((GuiNpcButton)button).getValue());
            GuiCreationExtra.this.playerdata.clearEntity();
            GuiCreationExtra.this.updateTexture();
        }
    }
    
    class GuiTypePixelmon extends GuiType
    {
        public GuiTypePixelmon(final String name) {
            super(name);
        }
        
        @Override
        public void initGui() {
            final GuiCustomScroll scroll = new GuiCustomScroll(GuiCreationExtra.this, 1);
            scroll.setSize(120, 200);
            scroll.guiLeft = GuiCreationExtra.this.guiLeft + 120;
            scroll.guiTop = GuiCreationExtra.this.guiTop + 20;
            GuiCreationExtra.this.addScroll(scroll);
            scroll.setList(PixelmonHelper.getPixelmonList());
            scroll.setSelected(PixelmonHelper.getName(GuiCreationExtra.this.entity));
        }
        
        @Override
        public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
            final String name = scroll.getSelected();
            GuiCreationExtra.this.playerdata.setExtra(GuiCreationExtra.this.entity, "name", name);
            GuiCreationExtra.this.updateTexture();
        }
    }
    
    class GuiTypeDoggyStyle extends GuiType
    {
        public GuiTypeDoggyStyle(final String name) {
            super(name);
        }
        
        @Override
        public void initGui() {
            Enum breed = null;
            try {
                final Method method = GuiCreationExtra.this.entity.getClass().getMethod("getBreedID", (Class<?>[])new Class[0]);
                breed = (Enum)method.invoke(GuiCreationExtra.this.entity, new Object[0]);
            }
            catch (final Exception ex) {}
            GuiCreationExtra.this.addButton(new GuiButtonBiDirectional(11, GuiCreationExtra.this.guiLeft + 120, GuiCreationExtra.this.guiTop + 45, 50, 20, new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26" }, breed.ordinal()));
        }
        
        @Override
        public void actionPerformed(final GuiButton button) {
            if (button.field_146127_k != 11) {
                return;
            }
            final int breed = ((GuiNpcButton)button).getValue();
            final EntityLivingBase entity = GuiCreationExtra.this.playerdata.getEntity(GuiCreationExtra.this.npc);
            GuiCreationExtra.this.playerdata.setExtra(entity, "breed", ((GuiNpcButton)button).getValue() + "");
            GuiCreationExtra.this.updateTexture();
        }
    }
}
