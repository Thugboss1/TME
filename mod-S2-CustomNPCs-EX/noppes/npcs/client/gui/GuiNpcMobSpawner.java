// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.entity.EntityList;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.command.ICommandSender;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import noppes.npcs.client.controllers.ClientCloneController;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.lang.reflect.Modifier;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.ArrayList;
import noppes.npcs.client.gui.util.GuiMenuSideButton;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiMenuTopButton;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import net.minecraft.client.gui.GuiScreen;
import java.util.List;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiNpcMobSpawner extends GuiNPCInterface implements IGuiData
{
    private GuiCustomScroll scroll;
    private int posX;
    private int posY;
    private int posZ;
    private List<String> list;
    private static int showingClones;
    private static String search;
    private int activeTab;
    
    public GuiNpcMobSpawner(final int i, final int j, final int k) {
        this.activeTab = 1;
        this.xSize = 256;
        this.posX = i;
        this.posY = j;
        this.posZ = k;
        this.closeOnEsc = true;
        this.setBackground("menubg.png");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiTop += 10;
        if (this.scroll == null) {
            (this.scroll = new GuiCustomScroll(this, 0)).setSize(165, 188);
        }
        else {
            this.scroll.clear();
        }
        this.scroll.guiLeft = this.guiLeft + 4;
        this.scroll.guiTop = this.guiTop + 26;
        this.addScroll(this.scroll);
        this.addTextField(new GuiNpcTextField(1, this, this.field_146289_q, this.guiLeft + 4, this.guiTop + 4, 165, 20, GuiNpcMobSpawner.search));
        GuiMenuTopButton button;
        this.addTopButton(button = new GuiMenuTopButton(3, this.guiLeft + 4, this.guiTop - 17, "spawner.clones"));
        button.active = (GuiNpcMobSpawner.showingClones == 0);
        this.addTopButton(button = new GuiMenuTopButton(4, button, "spawner.entities"));
        button.active = (GuiNpcMobSpawner.showingClones == 1);
        this.addTopButton(button = new GuiMenuTopButton(5, button, "gui.server"));
        button.active = (GuiNpcMobSpawner.showingClones == 2);
        this.addButton(new GuiNpcButton(1, this.guiLeft + 170, this.guiTop + 6, 82, 20, "item.monsterPlacer.name"));
        this.addButton(new GuiNpcButton(2, this.guiLeft + 170, this.guiTop + 100, 82, 20, "spawner.mobspawner"));
        if (GuiNpcMobSpawner.showingClones == 0 || GuiNpcMobSpawner.showingClones == 2) {
            this.addSideButton(new GuiMenuSideButton(21, this.guiLeft - 69, this.guiTop + 2, 70, 22, "Tab 1"));
            this.addSideButton(new GuiMenuSideButton(22, this.guiLeft - 69, this.guiTop + 23, 70, 22, "Tab 2"));
            this.addSideButton(new GuiMenuSideButton(23, this.guiLeft - 69, this.guiTop + 44, 70, 22, "Tab 3"));
            this.addSideButton(new GuiMenuSideButton(24, this.guiLeft - 69, this.guiTop + 65, 70, 22, "Tab 4"));
            this.addSideButton(new GuiMenuSideButton(25, this.guiLeft - 69, this.guiTop + 86, 70, 22, "Tab 5"));
            this.addSideButton(new GuiMenuSideButton(26, this.guiLeft - 69, this.guiTop + 107, 70, 22, "Tab 6"));
            this.addSideButton(new GuiMenuSideButton(27, this.guiLeft - 69, this.guiTop + 128, 70, 22, "Tab 7"));
            this.addSideButton(new GuiMenuSideButton(28, this.guiLeft - 69, this.guiTop + 149, 70, 22, "Tab 8"));
            this.addSideButton(new GuiMenuSideButton(29, this.guiLeft - 69, this.guiTop + 170, 70, 22, "Tab 9"));
            this.addButton(new GuiNpcButton(6, this.guiLeft + 170, this.guiTop + 30, 82, 20, "gui.remove"));
            this.getSideButton(20 + this.activeTab).active = true;
            this.showClones();
        }
        else {
            this.showEntities();
        }
    }
    
    private void showEntities() {
        final ArrayList<String> list = new ArrayList<String>();
        final List<Class> classes = new ArrayList<Class>();
        for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
            final Class<? extends Entity> c = ent.getEntityClass();
            final String name = ent.getName();
            try {
                if (classes.contains(c) || !EntityLiving.class.isAssignableFrom(c) || c.getConstructor(World.class) == null || Modifier.isAbstract(c.getModifiers())) {
                    continue;
                }
                list.add(name.toString());
                classes.add(c);
            }
            catch (final SecurityException e) {
                e.printStackTrace();
            }
            catch (final NoSuchMethodException ex) {}
        }
        this.list = list;
        this.scroll.setList(this.getSearchList());
    }
    
    private void showClones() {
        if (GuiNpcMobSpawner.showingClones == 2) {
            Client.sendData(EnumPacketServer.CloneList, this.activeTab);
            return;
        }
        final ArrayList<String> list = new ArrayList<String>();
        this.list = ClientCloneController.Instance.getClones(this.activeTab);
        this.scroll.setList(this.getSearchList());
    }
    
    @Override
    public void func_73869_a(final char c, final int i) {
        super.func_73869_a(c, i);
        if (GuiNpcMobSpawner.search.equals(this.getTextField(1).func_146179_b())) {
            return;
        }
        GuiNpcMobSpawner.search = this.getTextField(1).func_146179_b().toLowerCase();
        this.scroll.setList(this.getSearchList());
    }
    
    private List<String> getSearchList() {
        if (GuiNpcMobSpawner.search.isEmpty()) {
            return new ArrayList<String>(this.list);
        }
        final List<String> list = new ArrayList<String>();
        for (final String name : this.list) {
            if (name.toLowerCase().contains(GuiNpcMobSpawner.search)) {
                list.add(name);
            }
        }
        return list;
    }
    
    private NBTTagCompound getCompound() {
        final String sel = this.scroll.getSelected();
        if (sel == null) {
            return null;
        }
        if (GuiNpcMobSpawner.showingClones == 0) {
            return ClientCloneController.Instance.getCloneData((ICommandSender)this.player, sel, this.activeTab);
        }
        final Entity entity = EntityList.func_188429_b(new ResourceLocation(sel), (World)Minecraft.func_71410_x().field_71441_e);
        if (entity == null) {
            return null;
        }
        final NBTTagCompound compound = new NBTTagCompound();
        entity.func_184198_c(compound);
        return compound;
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        final int id = guibutton.field_146127_k;
        if (id == 0) {
            this.close();
        }
        if (id == 1) {
            if (GuiNpcMobSpawner.showingClones == 2) {
                final String sel = this.scroll.getSelected();
                if (sel == null) {
                    return;
                }
                Client.sendData(EnumPacketServer.SpawnMob, true, this.posX, this.posY, this.posZ, sel, this.activeTab);
                this.close();
            }
            else {
                final NBTTagCompound compound = this.getCompound();
                if (compound == null) {
                    return;
                }
                Client.sendData(EnumPacketServer.SpawnMob, false, this.posX, this.posY, this.posZ, compound);
                this.close();
            }
        }
        if (id == 2) {
            if (GuiNpcMobSpawner.showingClones == 2) {
                final String sel = this.scroll.getSelected();
                if (sel == null) {
                    return;
                }
                Client.sendData(EnumPacketServer.MobSpawner, true, this.posX, this.posY, this.posZ, sel, this.activeTab);
                this.close();
            }
            else {
                final NBTTagCompound compound = this.getCompound();
                if (compound == null) {
                    return;
                }
                Client.sendData(EnumPacketServer.MobSpawner, false, this.posX, this.posY, this.posZ, compound);
                this.close();
            }
        }
        if (id == 3) {
            GuiNpcMobSpawner.showingClones = 0;
            this.func_73866_w_();
        }
        if (id == 4) {
            GuiNpcMobSpawner.showingClones = 1;
            this.func_73866_w_();
        }
        if (id == 5) {
            GuiNpcMobSpawner.showingClones = 2;
            this.func_73866_w_();
        }
        if (id == 6 && this.scroll.getSelected() != null) {
            if (GuiNpcMobSpawner.showingClones == 2) {
                Client.sendData(EnumPacketServer.CloneRemove, this.activeTab, this.scroll.getSelected());
                return;
            }
            ClientCloneController.Instance.removeClone(this.scroll.getSelected(), this.activeTab);
            this.scroll.selected = -1;
            this.func_73866_w_();
        }
        if (id > 20) {
            this.activeTab = id - 20;
            this.func_73866_w_();
        }
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        final NBTTagList nbtlist = compound.func_150295_c("List", 8);
        final List<String> list = new ArrayList<String>();
        for (int i = 0; i < nbtlist.func_74745_c(); ++i) {
            list.add(nbtlist.func_150307_f(i));
        }
        this.list = list;
        this.scroll.setList(this.getSearchList());
    }
    
    static {
        GuiNpcMobSpawner.showingClones = 0;
        GuiNpcMobSpawner.search = "";
    }
}
