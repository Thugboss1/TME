// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.VampirismMod;
import org.apache.commons.lang3.StringUtils;
import net.minecraft.client.gui.GuiButton;
import java.util.Random;
import java.util.Collection;
import net.minecraft.client.gui.GuiOptionButton;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import de.teamlapen.lib.lib.util.UtilLib;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiNameSword extends GuiScreen
{
    private static final String[] sword_names;
    private final String yes;
    private final String no;
    private final List<String> listLines;
    private final String text1;
    private final String text2;
    private final ItemStack sword;
    private GuiTextField nameField;
    
    public GuiNameSword(final ItemStack sword) {
        this.listLines = new ArrayList<String>();
        this.yes = UtilLib.translate("gui.yes");
        this.no = UtilLib.translate("gui.no");
        this.text1 = UtilLib.translate("gui.vampirism.name_sword.title");
        this.text2 = UtilLib.translate("gui.vampirism.name_sword.text");
        this.sword = sword;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, this.text1, this.field_146294_l / 2, 70, 16777215);
        int i = 90;
        for (final String s : this.listLines) {
            this.func_73732_a(this.field_146289_q, s, this.field_146294_l / 2, i, 16777215);
            i += this.field_146289_q.field_78288_b;
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
        this.nameField.func_146194_f();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(new GuiOptionButton(0, this.field_146294_l / 2 - 155, this.field_146295_m / 6 + 96, this.yes));
        this.field_146292_n.add(new GuiOptionButton(1, this.field_146294_l / 2 - 155 + 160, this.field_146295_m / 6 + 96, this.no));
        (this.nameField = new GuiTextField(2, this.field_146289_q, this.field_146294_l / 2 - 155 + 77, this.field_146295_m / 6 + 70, 155, 12)).func_146193_g(-1);
        this.nameField.func_146204_h(-1);
        this.nameField.func_146185_a(true);
        this.nameField.func_146203_f(35);
        this.listLines.clear();
        this.listLines.addAll(this.field_146289_q.func_78271_c(this.text2, this.field_146294_l - 50));
        this.nameField.func_146180_a(GuiNameSword.sword_names[new Random().nextInt(GuiNameSword.sword_names.length)]);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146127_k == 0) {
            final String name = this.nameField.func_146179_b();
            if (!StringUtils.isBlank((CharSequence)name)) {
                this.sword.func_151001_c(name);
                VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("ni", name));
            }
        }
        else if (button.field_146127_k == 1) {
            VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("ni", "DO_NOT_NAME"));
        }
        this.field_146297_k.func_147108_a((GuiScreen)null);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        this.nameField.func_146201_a(typedChar, keyCode);
        super.func_73869_a(typedChar, keyCode);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.nameField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    static {
        sword_names = new String[] { "Felthorn", "Aetherius", "Agatha", "Alpha", "Amnesia", "Anduril", "Apocalypse", "Armageddon", "Arondite", "Ashrune", "Betrayal", "Betrayer", "Blackout", "Blazefury", "Blazeguard", "Blinkstrike", "Bloodquench", "Bloodweep", "Brutality", "Celeste", "Chaos", "Cometfell", "Convergence", "Darkheart", "Dawn", "Dawnbreaker", "Deathbringer", "Deathraze", "Decimation", "Desolation", "Destiny's Song", "Dirge", "Doomblade", "Doombringer", "Draughtbane", "Due Diligence", "Echo", "Eclipse", "Endbringer", "Epilogue", "Espada", "Extinction", "Faithkeeper", "Fate", "Fleshrender", "Florance", "Frenzy", "Fury", "Ghost Reaver", "Ghostwalker", "Gladius", "Glimmer", "Godslayer", "Grasscutter", "Gutrender", "Hatred's Bite", "Heartseeker", "Heartstriker", "Hell's Scream", "Hellfire", "Piece Maker", "Hellreaver", "Honor's Call", "Hope's End", "Infamy", "Interrogator", "Justifier", "Kinslayer", "Klinge", "Knightfall", "Lament", "Lazarus", "Lifedrinker", "Light's Bane", "Lightbane", "Lightbringer", "Lightning", "Limbo", "Loyalty", "Malice", "Mangler", "Massacre", "Mercy", "Misery", "Mournblade", "Narcoleptic", "Needle", "Nethersbane", "Night's Edge", "Night's Fall", "Nightbane", "Nightcrackle", "Nightfall", "Nirvana", "Oathbreaker", "Oathkeeper", "Oblivion", "Omega", "Orenmir", "Peacekeeper", "Persuasion", "Prick", "Purifier", "Rage", "Ragespike", "Ragnarok", "Reckoning", "Reign", "Remorse", "Requiem", "Retirement", "Rigormortis", "Savagery", "Scalpel", "Scar", "Seethe", "Severance", "Shadow Strike", "Shadowsteel", "Silence", "Silencer", "Silver Saber", "Silverlight", "Skullcrusher", "Slice of Life", "Soul Reaper", "Soulblade", "Soulrapier", "Spada", "Spike", "Spineripper", "Spiteblade", "Stalker", "Starshatterer", "Sting", "Stinger", "Storm", "Storm Breaker", "Stormbringer", "Stormcaller", "Story-Weaver", "Striker", "Sun Strike", "Suspension", "Swan Song", "The Ambassador", "The Black Blade", "The End", "The Facelifter", "The Light", "The Oculus", "The Stake", "The Untamed", "The Unyielding", "The Void", "Thorn", "Thunder", "Toothpick", "Tranquility", "Treachery", "Trinity", "Tyrhung", "Unending Tyranny", "Unholy Might", "Valkyrie", "Vanquisher", "Vengeance", "Venom", "Venomshank", "Warmonger", "Widow Maker", "Willbreaker", "Winterthorn", "Wit's End", "Witherbrand", "Wolf", "Worldbreaker", "Worldslayer" };
    }
}
