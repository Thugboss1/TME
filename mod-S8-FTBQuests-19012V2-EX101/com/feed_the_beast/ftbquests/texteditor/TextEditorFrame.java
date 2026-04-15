// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.texteditor;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.edit.MessageEditObject;
import java.util.Collection;
import java.util.Arrays;
import java.awt.event.ActionEvent;
import java.io.InputStream;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import net.minecraft.client.resources.I18n;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.Container;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import java.awt.Image;
import javax.imageio.ImageIO;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import com.feed_the_beast.ftbquests.quest.Quest;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;

public class TextEditorFrame extends JFrame
{
    private static BufferedImage logo;
    public final Quest quest;
    private final String originalTitle;
    private final String originalSubtitle;
    private final String originalDescription;
    public final JTextField title;
    public final JTextField subtitle;
    public final JTextArea description;
    public final JButton save;
    public final JButton reset;
    
    public static void open(final Quest quest) {
        new TextEditorFrame(quest).requestFocus();
    }
    
    private TextEditorFrame(final Quest q) {
        super("FTB Quests Text Editor | " + q.chapter.getTitle() + " | " + q.getTitle());
        this.quest = q;
        this.originalTitle = this.quest.title;
        this.originalSubtitle = this.quest.subtitle;
        this.originalDescription = String.join("\n", this.quest.description);
        if (TextEditorFrame.logo == null) {
            try (final InputStream stream = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("ftbquests", "textures/logotransparent.png")).func_110527_b()) {
                TextEditorFrame.logo = ImageIO.read(stream);
            }
            catch (final Exception ex) {}
        }
        if (TextEditorFrame.logo != null) {
            this.setIconImage(TextEditorFrame.logo);
        }
        this.setResizable(true);
        this.setDefaultCloseOperation(2);
        final JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, 3));
        panel.add(this.title = new JTextField(this.originalTitle, 75));
        panel.add(this.subtitle = new JTextField(this.originalSubtitle, 75));
        panel.add(this.description = new JTextArea(this.originalDescription, 30, 75));
        this.title.setBorder(new TitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true), I18n.func_135052_a("ftbquests.title", new Object[0])));
        this.subtitle.setBorder(new TitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true), I18n.func_135052_a("ftbquests.quest.subtitle", new Object[0])));
        this.description.setBorder(new TitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true), I18n.func_135052_a("ftbquests.quest.description", new Object[0])));
        final JPanel buttonPanel = new JPanel();
        buttonPanel.add(this.reset = new JButton("Reset"));
        buttonPanel.add(this.save = new JButton("Save"));
        this.reset.addActionListener(this::resetClicked);
        this.save.addActionListener(this::saveClicked);
        panel.add(buttonPanel);
        this.setContentPane(panel);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    
    private void resetClicked(final ActionEvent event) {
        this.title.setText(this.originalTitle);
        this.subtitle.setText(this.originalSubtitle);
        this.description.setText(this.originalDescription);
    }
    
    private void saveClicked(final ActionEvent event) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            this.quest.title = this.title.getText().trim();
            this.quest.subtitle = this.subtitle.getText().trim();
            this.quest.description.clear();
            this.quest.description.addAll(Arrays.asList(this.description.getText().split("\n")));
            this.quest.clearCachedData();
            this.setTitle("FTB Quests Text Editor | " + this.quest.chapter.getTitle() + " | " + this.quest.getTitle());
            new MessageEditObject(this.quest).sendToServer();
        });
    }
}
