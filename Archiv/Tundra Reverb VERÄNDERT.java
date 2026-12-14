package com.makemoremoney.tundrareverb;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here

import com.makemoremoney.staticdelaydoubleclass.*;


//[/user-imports]


public class TundraReverb extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

@SuppressWarnings("this-escape") 
public TundraReverb( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Tundra Reverb", ModuleType.ModuleType_Effect, 3.6 );

   InitializeControls();


   canBeBypassed = true;
   SetSkin( "411d48b8968c4513b5d41809081aa0b2" );
}

void InitializeControls()
{

   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( false );
   rectangle0.SetPosition( 0, 0 );
   rectangle0.SetSize( 259, 360 );
   rectangle0.SetRectangleColor( new Color( 174, 189, 215, 172 ) );
   rectangle0.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle0.SetBorderSize( 0 );
   rectangle0.SetCornerSize( 0 );

   rectangle6 = new VoltageRectangle( "rectangle6", "rectangle6", this );
   AddComponent( rectangle6 );
   rectangle6.SetWantsMouseNotifications( false );
   rectangle6.SetPosition( 3, 101 );
   rectangle6.SetSize( 125, 256 );
   rectangle6.SetRectangleColor( new Color( 255, 255, 255, 75 ) );
   rectangle6.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   rectangle6.SetBorderSize( 2 );
   rectangle6.SetCornerSize( 2 );

   rectangle4 = new VoltageRectangle( "rectangle4", "rectangle4", this );
   AddComponent( rectangle4 );
   rectangle4.SetWantsMouseNotifications( false );
   rectangle4.SetPosition( 131, 33 );
   rectangle4.SetSize( 125, 270 );
   rectangle4.SetRectangleColor( new Color( 255, 255, 255, 75 ) );
   rectangle4.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   rectangle4.SetBorderSize( 2 );
   rectangle4.SetCornerSize( 2 );

   rectangle5 = new VoltageRectangle( "rectangle5", "rectangle5", this );
   AddComponent( rectangle5 );
   rectangle5.SetWantsMouseNotifications( false );
   rectangle5.SetPosition( 131, 306 );
   rectangle5.SetSize( 125, 51 );
   rectangle5.SetRectangleColor( new Color( 255, 255, 255, 111 ) );
   rectangle5.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   rectangle5.SetBorderSize( 2 );
   rectangle5.SetCornerSize( 2 );

   rectangle3 = new VoltageRectangle( "rectangle3", "rectangle3", this );
   AddComponent( rectangle3 );
   rectangle3.SetWantsMouseNotifications( false );
   rectangle3.SetPosition( 3, 33 );
   rectangle3.SetSize( 125, 68 );
   rectangle3.SetRectangleColor( new Color( 255, 255, 255, 111 ) );
   rectangle3.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   rectangle3.SetBorderSize( 2 );
   rectangle3.SetCornerSize( 2 );

   audioInL = new VoltageAudioJack( "Audio Input", "Audio Input L", this, JackType.JackType_AudioInput );
   AddComponent( audioInL );
   audioInL.SetWantsMouseNotifications( false );
   audioInL.SetPosition( 18, 36 );
   audioInL.SetSize( 37, 37 );
   audioInL.SetSkin( "Jack Straight" );

   audioInR = new VoltageAudioJack( "Audio Input R", "Audio Input R", this, JackType.JackType_AudioInput );
   AddComponent( audioInR );
   audioInR.SetWantsMouseNotifications( false );
   audioInR.SetPosition( 76, 36 );
   audioInR.SetSize( 37, 37 );
   audioInR.SetSkin( "Jack Straight" );

   wmInput = new VoltageAudioJack( "WM Input", "WM Input", this, JackType.JackType_AudioInput );
   AddComponent( wmInput );
   wmInput.SetWantsMouseNotifications( false );
   wmInput.SetPosition( 96, 315 );
   wmInput.SetSize( 25, 25 );
   wmInput.SetSkin( "Jack Round Mint Ring" );

   dampmodInput = new VoltageAudioJack( "Damp Mod Input", "Damp Mod Input", this, JackType.JackType_AudioInput );
   AddComponent( dampmodInput );
   dampmodInput.SetWantsMouseNotifications( false );
   dampmodInput.SetPosition( 96, 235 );
   dampmodInput.SetSize( 25, 25 );
   dampmodInput.SetSkin( "Jack Round Mint Ring" );

   freqmodInput = new VoltageAudioJack( "Frequency Mod Input", "Frequency Mod Input", this, JackType.JackType_AudioInput );
   AddComponent( freqmodInput );
   freqmodInput.SetWantsMouseNotifications( false );
   freqmodInput.SetPosition( 224, 192 );
   freqmodInput.SetSize( 25, 25 );
   freqmodInput.SetSkin( "Jack Round Mint Ring" );

   bwmodInput = new VoltageAudioJack( "Bw Mod Input", "Bw Mod Input", this, JackType.JackType_AudioInput );
   AddComponent( bwmodInput );
   bwmodInput.SetWantsMouseNotifications( false );
   bwmodInput.SetPosition( 224, 263 );
   bwmodInput.SetSize( 25, 25 );
   bwmodInput.SetSkin( "Jack Round Mint Ring" );

   audioOutL = new VoltageAudioJack( "outL", "Audio Out L", this, JackType.JackType_AudioOutput );
   AddComponent( audioOutL );
   audioOutL.SetWantsMouseNotifications( false );
   audioOutL.SetPosition( 156, 313 );
   audioOutL.SetSize( 37, 37 );
   audioOutL.SetSkin( "Jack Straight" );

   audioOutR = new VoltageAudioJack( "outR", "Audio Out R", this, JackType.JackType_AudioOutput );
   AddComponent( audioOutR );
   audioOutR.SetWantsMouseNotifications( false );
   audioOutR.SetPosition( 194, 313 );
   audioOutR.SetSize( 37, 37 );
   audioOutR.SetSkin( "Jack Straight" );

   wmModAmount = new VoltageKnob( "Wet Mix Mod Amount", "Wet-Mix Mod Amount", this, 0.00, 1.00, 0.00 );
   AddComponent( wmModAmount );
   wmModAmount.SetWantsMouseNotifications( false );
   wmModAmount.SetPosition( 56, 310 );
   wmModAmount.SetSize( 35, 35 );
   wmModAmount.SetSkin( "Knurled Plastic White" );
   wmModAmount.SetRingSkin( "Ramp White/Red" );
   wmModAmount.SetRange( 0.00, 1.00, 0.00, false, 0 );
   wmModAmount.SetKnobParams( 225, 135 );
   wmModAmount.DisplayValueInPercent( true );
   wmModAmount.SetKnobAdjustsRing( true );

   freqModAmount = new VoltageKnob( "Frequency Mod Amount", "Frequency Mod Amount", this, 0.00, 1.00, 0.00 );
   AddComponent( freqModAmount );
   freqModAmount.SetWantsMouseNotifications( false );
   freqModAmount.SetPosition( 184, 187 );
   freqModAmount.SetSize( 35, 35 );
   freqModAmount.SetSkin( "Knurled Plastic White" );
   freqModAmount.SetRingSkin( "Ramp White/Red" );
   freqModAmount.SetRange( 0.00, 1.00, 0.00, false, 0 );
   freqModAmount.SetKnobParams( 225, 135 );
   freqModAmount.DisplayValueInPercent( true );
   freqModAmount.SetKnobAdjustsRing( true );

   bwModAmount = new VoltageKnob( "Bw Mod Amount", "Bw Mod Amount", this, 0.00, 1.00, 0.00 );
   AddComponent( bwModAmount );
   bwModAmount.SetWantsMouseNotifications( false );
   bwModAmount.SetPosition( 184, 258 );
   bwModAmount.SetSize( 35, 35 );
   bwModAmount.SetSkin( "Knurled Plastic White" );
   bwModAmount.SetRingSkin( "Ramp White/Red" );
   bwModAmount.SetRange( 0.00, 1.00, 0.00, false, 0 );
   bwModAmount.SetKnobParams( 225, 135 );
   bwModAmount.DisplayValueInPercent( true );
   bwModAmount.SetKnobAdjustsRing( true );

   dampModAmount = new VoltageKnob( "Damping Mod Amount", "Damping Mod Amount", this, 0.00, 1.00, 0.00 );
   AddComponent( dampModAmount );
   dampModAmount.SetWantsMouseNotifications( false );
   dampModAmount.SetPosition( 56, 230 );
   dampModAmount.SetSize( 35, 35 );
   dampModAmount.SetSkin( "Knurled Plastic White" );
   dampModAmount.SetRingSkin( "Ramp White/Red" );
   dampModAmount.SetRange( 0.00, 1.00, 0.00, false, 0 );
   dampModAmount.SetKnobParams( 225, 135 );
   dampModAmount.DisplayValueInPercent( true );
   dampModAmount.SetKnobAdjustsRing( true );

   wetAmount = new VoltageKnob( "wetAmount", "Wet-Mix", this, 0, 1.0, .5 );
   AddComponent( wetAmount );
   wetAmount.SetWantsMouseNotifications( false );
   wetAmount.SetPosition( 12, 307 );
   wetAmount.SetSize( 41, 41 );
   wetAmount.SetSkin( "Dial White" );
   wetAmount.SetRange( 0, 1.0, .5, false, 0 );
   wetAmount.SetKnobParams( 225, 135 );
   wetAmount.DisplayValueInPercent( true );
   wetAmount.SetKnobAdjustsRing( true );

   dampingKnob = new VoltageKnob( "dampingKnob", "Damping", this, 0, 1.0, .5 );
   AddComponent( dampingKnob );
   dampingKnob.SetWantsMouseNotifications( false );
   dampingKnob.SetPosition( 12, 227 );
   dampingKnob.SetSize( 41, 41 );
   dampingKnob.SetSkin( "Dial White" );
   dampingKnob.SetRange( 0, 1.0, .5, false, 0 );
   dampingKnob.SetKnobParams( 225, 135 );
   dampingKnob.DisplayValueInPercent( true );
   dampingKnob.SetKnobAdjustsRing( true );

   freqKnob = new VoltageKnob( "Frequency", "Frequency", this, 0, 1.0, .5 );
   AddComponent( freqKnob );
   freqKnob.SetWantsMouseNotifications( false );
   freqKnob.SetPosition( 140, 184 );
   freqKnob.SetSize( 41, 41 );
   freqKnob.SetSkin( "Dial Sky" );
   freqKnob.SetRange( 0, 1.0, .5, false, 0 );
   freqKnob.SetKnobParams( 225, 135 );
   freqKnob.DisplayValueInPercent( false );
   freqKnob.SetKnobAdjustsRing( true );
   freqKnob.SetRangeSkewValue( 2, false );

   bwKnob = new VoltageKnob( "Bandwidth", "Bandwidth", this, 0, 1.0, .5 );
   AddComponent( bwKnob );
   bwKnob.SetWantsMouseNotifications( false );
   bwKnob.SetPosition( 140, 255 );
   bwKnob.SetSize( 41, 41 );
   bwKnob.SetSkin( "Dial Sky" );
   bwKnob.SetRange( 0, 1.0, .5, false, 0 );
   bwKnob.SetKnobParams( 225, 135 );
   bwKnob.DisplayValueInPercent( true );
   bwKnob.SetKnobAdjustsRing( true );

   decayKnob = new VoltageKnob( "decayKnob", "Decay", this, 0, 1.0, .75 );
   AddComponent( decayKnob );
   decayKnob.SetWantsMouseNotifications( false );
   decayKnob.SetPosition( 34, 133 );
   decayKnob.SetSize( 64, 64 );
   decayKnob.SetSkin( "Cosmo v2 Large" );
   decayKnob.SetRingSkin( "Ramp Blue3/White" );
   decayKnob.SetRange( 0, 1.0, .75, false, 0 );
   decayKnob.SetKnobParams( 225, 135 );
   decayKnob.DisplayValueInPercent( true );
   decayKnob.SetKnobAdjustsRing( true );
   decayKnob.SetRangeSkewValue( 2.5, false );

   label00 = new VoltageLabel( "label00", "label00", this, "L (M)" );
   AddComponent( label00 );
   label00.SetWantsMouseNotifications( false );
   label00.SetPosition( 14, 76 );
   label00.SetSize( 45, 19 );
   label00.SetEditable( false, false );
   label00.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label00.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label00.SetColor( new Color( 255, 255, 255, 255 ) );
   label00.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label00.SetBorderColor( new Color( 201, 208, 141, 191 ) );
   label00.SetBorderSize( 1 );
   label00.SetMultiLineEdit( false );
   label00.SetIsNumberEditor( false );
   label00.SetNumberEditorRange( 0, 100 );
   label00.SetNumberEditorInterval( 1 );
   label00.SetNumberEditorUsesMouseWheel( false );
   label00.SetHasCustomTextHoverColor( false );
   label00.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label00.SetFont( "Comic Sans MS", 14, false, false );

   label1 = new VoltageLabel( "label1", "label1", this, "R" );
   AddComponent( label1 );
   label1.SetWantsMouseNotifications( false );
   label1.SetPosition( 72, 76 );
   label1.SetSize( 45, 19 );
   label1.SetEditable( false, false );
   label1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label1.SetColor( new Color( 255, 255, 255, 255 ) );
   label1.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label1.SetBorderColor( new Color( 201, 208, 141, 191 ) );
   label1.SetBorderSize( 1 );
   label1.SetMultiLineEdit( false );
   label1.SetIsNumberEditor( false );
   label1.SetNumberEditorRange( 0, 100 );
   label1.SetNumberEditorInterval( 1 );
   label1.SetNumberEditorUsesMouseWheel( false );
   label1.SetHasCustomTextHoverColor( false );
   label1.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label1.SetFont( "Comic Sans MS", 14, false, false );

   label05 = new VoltageLabel( "label05", "label05", this, "Decay" );
   AddComponent( label05 );
   label05.SetWantsMouseNotifications( false );
   label05.SetPosition( 13, 107 );
   label05.SetSize( 105, 19 );
   label05.SetEditable( false, false );
   label05.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label05.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label05.SetColor( new Color( 255, 255, 255, 255 ) );
   label05.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label05.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label05.SetBorderSize( 1 );
   label05.SetMultiLineEdit( false );
   label05.SetIsNumberEditor( false );
   label05.SetNumberEditorRange( 0, 100 );
   label05.SetNumberEditorInterval( 1 );
   label05.SetNumberEditorUsesMouseWheel( false );
   label05.SetHasCustomTextHoverColor( false );
   label05.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label05.SetFont( "Comic Sans MS", 14, false, false );

   label6 = new VoltageLabel( "label6", "label6", this, "Bandwidth" );
   AddComponent( label6 );
   label6.SetWantsMouseNotifications( false );
   label6.SetPosition( 141, 232 );
   label6.SetSize( 104, 19 );
   label6.SetEditable( false, false );
   label6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label6.SetColor( new Color( 255, 255, 255, 255 ) );
   label6.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label6.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label6.SetBorderSize( 1 );
   label6.SetMultiLineEdit( false );
   label6.SetIsNumberEditor( false );
   label6.SetNumberEditorRange( 0, 100 );
   label6.SetNumberEditorInterval( 1 );
   label6.SetNumberEditorUsesMouseWheel( false );
   label6.SetHasCustomTextHoverColor( false );
   label6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label6.SetFont( "Comic Sans MS", 14, false, false );

   label7 = new VoltageLabel( "label7", "label7", this, "Frequency" );
   AddComponent( label7 );
   label7.SetWantsMouseNotifications( false );
   label7.SetPosition( 141, 161 );
   label7.SetSize( 104, 19 );
   label7.SetEditable( false, false );
   label7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label7.SetColor( new Color( 255, 255, 255, 255 ) );
   label7.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label7.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label7.SetBorderSize( 1 );
   label7.SetMultiLineEdit( false );
   label7.SetIsNumberEditor( false );
   label7.SetNumberEditorRange( 0, 100 );
   label7.SetNumberEditorInterval( 1 );
   label7.SetNumberEditorUsesMouseWheel( false );
   label7.SetHasCustomTextHoverColor( false );
   label7.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label7.SetFont( "Comic Sans MS", 14, false, false );

   label9 = new VoltageLabel( "label9", "label9", this, "Filter Type" );
   AddComponent( label9 );
   label9.SetWantsMouseNotifications( false );
   label9.SetPosition( 141, 39 );
   label9.SetSize( 104, 19 );
   label9.SetEditable( false, false );
   label9.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label9.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label9.SetColor( new Color( 255, 255, 255, 255 ) );
   label9.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label9.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label9.SetBorderSize( 1 );
   label9.SetMultiLineEdit( false );
   label9.SetIsNumberEditor( false );
   label9.SetNumberEditorRange( 0, 100 );
   label9.SetNumberEditorInterval( 1 );
   label9.SetNumberEditorUsesMouseWheel( false );
   label9.SetHasCustomTextHoverColor( false );
   label9.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label9.SetFont( "Comic Sans MS", 14, false, false );

   label06 = new VoltageLabel( "label06", "label06", this, "Damping" );
   AddComponent( label06 );
   label06.SetWantsMouseNotifications( false );
   label06.SetPosition( 13, 201 );
   label06.SetSize( 105, 19 );
   label06.SetEditable( false, false );
   label06.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label06.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label06.SetColor( new Color( 255, 255, 255, 255 ) );
   label06.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label06.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label06.SetBorderSize( 1 );
   label06.SetMultiLineEdit( false );
   label06.SetIsNumberEditor( false );
   label06.SetNumberEditorRange( 0, 100 );
   label06.SetNumberEditorInterval( 1 );
   label06.SetNumberEditorUsesMouseWheel( false );
   label06.SetHasCustomTextHoverColor( false );
   label06.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label06.SetFont( "Comic Sans MS", 14, false, false );

   label10 = new VoltageLabel( "label10", "label10", this, "Wet-Mix" );
   AddComponent( label10 );
   label10.SetWantsMouseNotifications( false );
   label10.SetPosition( 13, 281 );
   label10.SetSize( 105, 19 );
   label10.SetEditable( false, false );
   label10.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label10.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label10.SetColor( new Color( 255, 255, 255, 255 ) );
   label10.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label10.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label10.SetBorderSize( 1 );
   label10.SetMultiLineEdit( false );
   label10.SetIsNumberEditor( false );
   label10.SetNumberEditorRange( 0, 100 );
   label10.SetNumberEditorInterval( 1 );
   label10.SetNumberEditorUsesMouseWheel( false );
   label10.SetHasCustomTextHoverColor( false );
   label10.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label10.SetFont( "Comic Sans MS", 14, false, false );

   label07 = new VoltageLabel( "label07", "label07", this, "L" );
   AddComponent( label07 );
   label07.SetWantsMouseNotifications( false );
   label07.SetPosition( 137, 310 );
   label07.SetSize( 15, 43 );
   label07.SetEditable( false, false );
   label07.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label07.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label07.SetColor( new Color( 255, 255, 255, 255 ) );
   label07.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label07.SetBorderColor( new Color( 141, 46, 208, 191 ) );
   label07.SetBorderSize( 1 );
   label07.SetMultiLineEdit( false );
   label07.SetIsNumberEditor( false );
   label07.SetNumberEditorRange( 0, 100 );
   label07.SetNumberEditorInterval( 1 );
   label07.SetNumberEditorUsesMouseWheel( false );
   label07.SetHasCustomTextHoverColor( false );
   label07.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label07.SetFont( "Comic Sans MS", 14, false, false );

   label08 = new VoltageLabel( "label08", "label08", this, "R" );
   AddComponent( label08 );
   label08.SetWantsMouseNotifications( false );
   label08.SetPosition( 235, 310 );
   label08.SetSize( 15, 43 );
   label08.SetEditable( false, false );
   label08.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label08.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label08.SetColor( new Color( 255, 255, 255, 255 ) );
   label08.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label08.SetBorderColor( new Color( 141, 46, 208, 191 ) );
   label08.SetBorderSize( 1 );
   label08.SetMultiLineEdit( false );
   label08.SetIsNumberEditor( false );
   label08.SetNumberEditorRange( 0, 100 );
   label08.SetNumberEditorInterval( 1 );
   label08.SetNumberEditorUsesMouseWheel( false );
   label08.SetHasCustomTextHoverColor( false );
   label08.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label08.SetFont( "Comic Sans MS", 14, false, false );

   moduleLabel = new VoltageLabel( "Module Label", "Module Label", this, "Tundra Reverb" );
   AddComponent( moduleLabel );
   moduleLabel.SetWantsMouseNotifications( false );
   moduleLabel.SetPosition( 3, 3 );
   moduleLabel.SetSize( 253, 27 );
   moduleLabel.SetEditable( false, false );
   moduleLabel.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   moduleLabel.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   moduleLabel.SetColor( new Color( 244, 240, 241, 255 ) );
   moduleLabel.SetBkColor( new Color( 79, 178, 212, 75 ) );
   moduleLabel.SetBorderColor( new Color( 206, 46, 208, 191 ) );
   moduleLabel.SetBorderSize( 1 );
   moduleLabel.SetMultiLineEdit( false );
   moduleLabel.SetIsNumberEditor( false );
   moduleLabel.SetNumberEditorRange( 0, 100 );
   moduleLabel.SetNumberEditorInterval( 1 );
   moduleLabel.SetNumberEditorUsesMouseWheel( false );
   moduleLabel.SetHasCustomTextHoverColor( false );
   moduleLabel.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   moduleLabel.SetFont( "Trebuchet", 20, false, true );

   label03 = new VoltageLabel( "label03", "label03", this, "High Shelf" );
   AddComponent( label03 );
   label03.SetWantsMouseNotifications( false );
   label03.SetPosition( 167, 64 );
   label03.SetSize( 53, 20 );
   label03.SetEditable( false, false );
   label03.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label03.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label03.SetColor( new Color( 255, 255, 255, 255 ) );
   label03.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label03.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label03.SetBorderSize( 1 );
   label03.SetMultiLineEdit( false );
   label03.SetIsNumberEditor( false );
   label03.SetNumberEditorRange( 0, 100 );
   label03.SetNumberEditorInterval( 1 );
   label03.SetNumberEditorUsesMouseWheel( false );
   label03.SetHasCustomTextHoverColor( false );
   label03.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label03.SetFont( "Comic Sans MS", 14, false, false );

   label4 = new VoltageLabel( "label4", "label4", this, "Low Shelf" );
   AddComponent( label4 );
   label4.SetWantsMouseNotifications( false );
   label4.SetPosition( 167, 135 );
   label4.SetSize( 53, 19 );
   label4.SetEditable( false, false );
   label4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label4.SetColor( new Color( 255, 255, 255, 255 ) );
   label4.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label4.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label4.SetBorderSize( 1 );
   label4.SetMultiLineEdit( false );
   label4.SetIsNumberEditor( false );
   label4.SetNumberEditorRange( 0, 100 );
   label4.SetNumberEditorInterval( 1 );
   label4.SetNumberEditorUsesMouseWheel( false );
   label4.SetHasCustomTextHoverColor( false );
   label4.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label4.SetFont( "Comic Sans MS", 14, false, false );

   label8 = new VoltageLabel( "label8", "label8", this, "Peak EQ" );
   AddComponent( label8 );
   label8.SetWantsMouseNotifications( false );
   label8.SetPosition( 141, 100 );
   label8.SetSize( 39, 20 );
   label8.SetEditable( false, false );
   label8.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label8.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label8.SetColor( new Color( 255, 255, 255, 255 ) );
   label8.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label8.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label8.SetBorderSize( 1 );
   label8.SetMultiLineEdit( false );
   label8.SetIsNumberEditor( false );
   label8.SetNumberEditorRange( 0, 100 );
   label8.SetNumberEditorInterval( 1 );
   label8.SetNumberEditorUsesMouseWheel( false );
   label8.SetHasCustomTextHoverColor( false );
   label8.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label8.SetFont( "Comic Sans MS", 14, false, false );

   typeSwitch = new VoltageSwitch( "switch1", "switch1", this, 1 );
   AddComponent( typeSwitch );
   typeSwitch.SetWantsMouseNotifications( false );
   typeSwitch.SetPosition( 186, 90 );
   typeSwitch.SetSize( 15, 39 );
   typeSwitch.SetSkin( "3-State Slide Vertical" );
}



//-------------------------------------------------------------------------------
//  public void Initialize()

//  Initialize will get called shortly after your module's constructor runs. You can use it to
//  do any initialization that the auto-generated code doesn't handle.
//-------------------------------------------------------------------------------
@Override
public void Initialize()
{
   //[user-Initialize]   Add your own initialization code here

   float sr = (float) Values.SampleRate;

   r1 = new StaticDelayDouble(211, sr);
   r2 = new StaticDelayDouble(179, sr);
   
   for (int i = 0; i < 36; i++)
   {
      r[i] = new StaticDelayDouble(Tapschritte[i * 6 + 60], sr);
      r[i].newRoomsize(1.0f);
      rout[i] = 0.0f;
      onePoleHist[i] = 0.0f;
   }

   gainCorrection = 0.95f;  

   recalculateFilter(filtertype);   
   MyRBJFilter.aktualisieren();

   StartGuiUpdateTimer(); 

   //[/user-Initialize]
}


//-------------------------------------------------------------------------------
//  public void Destroy()

//  Destroy will get called just before your module gets deleted. You can use it to perform any
//  cleanup that's not handled automatically by Java.
//-------------------------------------------------------------------------------
@Override
public void Destroy()
{
   super.Destroy();
   //[user-Destroy]   Add your own module-getting-deleted code here



   //[/user-Destroy]
}


//-------------------------------------------------------------------------------
//  public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )

//  Notify will get called when various events occur - control values changing, timers firing, etc.
//-------------------------------------------------------------------------------
@Override
public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )
{
   //[user-Notify]   Add your own notification handling code between this line and the notify-close comment

   switch( notification )
   {
      case Knob_Changed:   // doubleValue is the new VoltageKnob value
      {
         if (component == wetAmount)
         {
            setWetMix(doubleValue);
         }
         else if (component == decayKnob)
         {
            setDecay(doubleValue);
         }
         else if (component == dampingKnob)
         {
            double thePole = 0.86f + 0.125f * doubleValue;
            thePole *= thePole;
            thePole *= thePole;
            onePoleA = (float) thePole; onePoleB = (float) (1.0f - thePole);          
         }
         else if (component == freqKnob)
         {
            freqPosition = doubleValue;
            recalculateFilter(filtertype);   
         }
         else if (component == bwKnob)
         {
            bwPosition = doubleValue;
            recalculateFilter(filtertype);   
         }
         break;
      }
         
      case Switch_Changed:   // doubleValue is the new switch value
      {
         if (component == typeSwitch)
         {
            filtertype = (int) doubleValue;
            recalculateFilter(filtertype);   
         }
         break;
      }
   
      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {
         recalculateFilter(filtertype);
         break;
      }
   }


   return true;
   //[/user-Notify]
}


//-------------------------------------------------------------------------------
//  public void ProcessSample()

//  ProcessSample is called once per sample. Usually it's where you read
//  from input jacks, process audio, and write it to your output jacks.
//  Since ProcesssSample gets called 48,000 times per second, offload CPU-intensive operations
//  to other threads when possible and avoid calling native functions.
//-------------------------------------------------------------------------------
@Override
public void ProcessSample()
{
   //[user-ProcessSample]   Add your own process-sampling code here
      
   double inL;
   double inR;

   if (!audioInR.IsConnected())
   {
      inL = inR = audioInL.GetValue();
   }
   else
   {
      inL = audioInL.GetValue();
      inR = audioInR.GetValue();
   }
   
   freqModulation = oned5 * freqmodInput.GetValue() * freqModAmount.GetValue();
   bwModulation   = oned5 * bwmodInput.GetValue()   * bwModAmount.GetValue();
   
   double SampleLR = REVLIMIT((inL + inR) * 0.425f);
   
   final float f = -2.0f / 36.0f;
      
   double temp = SampleLR + lastout * f;

   MyRBJFilter.aktualisieren();
   temp = MyRBJFilter.filter(temp);

   decayvalhist += (decayVal - decayvalhist) * 0.05f;
      
   double plusDec = decayvalhist * 0.996f;
   double minDec  = 0.2f * (1.0f - plusDec);
   
   double dampmod = oned5 * dampmodInput.GetValue() * dampModAmount.GetValue();
   double _onePoleA = Math.max(minPole, Math.min(maxPole, onePoleA + dampmod));    
   
   for (int j = 0; j < 36; j++) 
   {
      rout[j] = r[j].read();
      double decayed = temp * minDec + rout[j] * plusDec;
      onePoleHist[j] = decayed = decayed + (onePoleHist[j] - decayed) * _onePoleA;
      r[j].write(decayed);
   }
        
   double AusgabeL, AusgabeR;
   AusgabeL = rout[0];
   AusgabeR = rout[1];
   
   for (int i = 2; i < 36; i += 2)
   {
      AusgabeL += rout[i];
   }
   for (int i = 3; i < 36; i += 2)
   {
      AusgabeR += rout[i];
   }
   
   AusgabeL = blockDCL.process(AusgabeL);
   AusgabeR = blockDCR.process(AusgabeR);
   
   lastout = AusgabeL + AusgabeR;

   r1.write(AusgabeL);
   r2.write(AusgabeR); 
   
   double korrekturfaktor = 5.0f * (decayvalhist - 0.8f);
   korrekturfaktor *= korrekturfaktor;
   korrekturfaktor *= korrekturfaktor;
   korrekturfaktor *= korrekturfaktor;
   double decayKorrektur = gainCorrection * (1.5f + 9.0f * korrekturfaktor);
   
   AusgabeL = REVLIMIT(r1.read() * decayKorrektur);
   AusgabeR = REVLIMIT(r2.read() * decayKorrektur); 
   
   double wetmod = oned5 * wmInput.GetValue() * wmModAmount.GetValue();
   double _wetmix = Math.max(0.0f, Math.min(1.0f, wetMix + wetmod));    

   wetMixHist = (float) (wetMixHist * 0.99f + _wetmix * 0.01f);

   double plusWet = wetMixHist;
   double minwet  = 1.0f - plusWet;
   
   audioOutL.SetValue(minwet * inL + plusWet * AusgabeL);
   audioOutR.SetValue(minwet * inR + plusWet * AusgabeR);

   //[/user-ProcessSample]
}


//-------------------------------------------------------------------------------
//  public void ProcessBypassedSample()

//  ProcessBypassedSample gets called instead of ProcessSample when you've checked the "Can Be Bypassed" box
//  and a user has bypassed your module. If your module processes data from input jacks and then sends it to
//  output jack(s), make ProcessBypassedSample just send the data from the input jacks to the output jacks without
//  processing it.
//-------------------------------------------------------------------------------
@Override
public void ProcessBypassedSample()
{
   //[user-ProcessBypassedSample]   Add your own code here


   double inL;
   double inR;

   if (!audioInR.IsConnected())
   {
      inL = inR = audioInL.GetValue();
   }
   else
   {
      inL = audioInL.GetValue();
      inR = audioInR.GetValue();
   }
   
   audioOutL.SetValue(inL);
   audioOutR.SetValue(inR);


   //[/user-ProcessBypassedSample]
}


//-------------------------------------------------------------------------------
//  public String GetTooltipText( VoltageComponent component )

//  Gets called when a tooltip is about to display for a control. Override it if
//  you want to change what the tooltip displays - if you want a knob to work in logarithmic fashion,
//  for instance, you can translate the knob's current value to a log-based string and display it here.
//-------------------------------------------------------------------------------
@Override
public String GetTooltipText( VoltageComponent component )
{
   //[user-GetTooltipText]   Add your own code here

 
   if (component == freqKnob)
   {
      return String.format("%.1f Hz", asFilterHertz(freqKnob.GetValue()));
   }

   return super.GetTooltipText( component );
   //[/user-GetTooltipText]
}


//-------------------------------------------------------------------------------
//  public void EditComponentValue( VoltageComponent component, double newValue, String newText )

//  Gets called after a user clicks on a tooltip and types in a new value for a control. Override this if
//  you've changed the default tooltip display (translating a linear value to logarithmic, for instance)
//  in GetTooltipText().
//-------------------------------------------------------------------------------
@Override
public void EditComponentValue( VoltageComponent component, double newValue, String newText )
{
   //[user-EditComponentValue]   Add your own code here

   // if (component == lfoRate)
   // {
      // If the user types in a value in Hz,
      // we need to map it to a value in the range
      // of 0 to 1.0.
      /*
      newValue = newValue - 0.2f;
      newValue = newValue / (10.0f - 0.2f);
      
      if (newValue > 1.0)
         newValue = 1.0;
      else if (newValue < 0)
         newValue = 0;         
      */
   // }
   
   //[/user-EditComponentValue]
   super.EditComponentValue( component, newValue, newText );
}


//-------------------------------------------------------------------------------
//  public void OnUndoRedo( String undoType, double newValue, Object optionalObject )

//  If you've created custom undo events via calls to CreateUndoEvent, you'll need to
//  process them in this function when they get triggered by undo/redo actions.
//-------------------------------------------------------------------------------
@Override
public void OnUndoRedo( String undoType, double newValue, Object optionalObject )
{
   //[user-OnUndoRedo]   Add your own code here

   // There's no need to write any custom undo code for
   // this module

   //[/user-OnUndoRedo]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformation()

//  Gets called when the module's state gets saved, typically when the user saves a preset with
//  this module in it. Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformation()
{
   //[user-GetStateInformation]   Add your own code here

   // There's no need to store any additional state information with
   // this module

   return null;
   //[/user-GetStateInformation]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformation(byte[] stateInfo)

//  Gets called when this module's state is getting restored, typically when a user opens a preset with
//  this module in it. The stateInfo parameter will contain whatever custom data you stored in GetStateInformation().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformation(byte[] stateInfo)
{
   //[user-SetStateInformation]   Add your own code here



   //[/user-SetStateInformation]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformationForVariations()

//  Gets called when a user saves a variation with this module in it.
//  Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformationForVariations()
{
   //[user-GetStateInformationForVariations]   Add your own code here



   return GetStateInformation();
   //[/user-GetStateInformationForVariations]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformationForVariations(byte[] stateInfo)

//  Gets called when a user loads a variation with this module in it.
//  The stateInfo parameter will contain whatever custom data you stored in GetStateInformationForVariations().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformationForVariations(byte[] stateInfo)
{
   //[user-SetStateInformationForVariations]   Add your own code here
   SetStateInformation(stateInfo);



   //[/user-SetStateInformationForVariations]
}


// Auto-generated variables
private VoltageSwitch typeSwitch;
private VoltageLabel label8;
private VoltageLabel label4;
private VoltageLabel label03;
private VoltageLabel moduleLabel;
private VoltageLabel label08;
private VoltageLabel label07;
private VoltageLabel label10;
private VoltageLabel label06;
private VoltageLabel label9;
private VoltageLabel label7;
private VoltageLabel label6;
private VoltageLabel label05;
private VoltageLabel label1;
private VoltageLabel label00;
private VoltageKnob decayKnob;
private VoltageKnob bwKnob;
private VoltageKnob freqKnob;
private VoltageKnob dampingKnob;
private VoltageKnob wetAmount;
private VoltageKnob dampModAmount;
private VoltageKnob bwModAmount;
private VoltageKnob freqModAmount;
private VoltageKnob wmModAmount;
private VoltageAudioJack audioOutR;
private VoltageAudioJack audioOutL;
private VoltageAudioJack bwmodInput;
private VoltageAudioJack freqmodInput;
private VoltageAudioJack dampmodInput;
private VoltageAudioJack wmInput;
private VoltageAudioJack audioInR;
private VoltageAudioJack audioInL;
private VoltageRectangle rectangle3;
private VoltageRectangle rectangle5;
private VoltageRectangle rectangle4;
private VoltageRectangle rectangle6;
private VoltageRectangle rectangle0;


//[user-code-and-variables]    Add your own variables and functions here

final float oned5 = 1.0f / 5.0f;
   
public double wetMix = 0.0f;
public double wetMixHist = wetMix;

public void setWetMix(double mix)
{
   wetMix = mix;
}

public double decayVal = 0.0f;

private final float minDecay = 0.8f;
private final float maxDecay = 1.0f;

public void setDecay(double val)
{
   decayVal = minDecay + 0.2f * val;
}

private double decayvalhist = 0.0f;

private final float minPole = 0.85f  * 0.85f  * 0.85f;
private final float maxPole = 0.975f * 0.975f * 0.975f;

public double dec       = 0.5f;
public double lastout   = 0.0f;

public StaticDelayDouble[] r = new StaticDelayDouble[36];
public double[] rout = new double[36];

private StaticDelayDouble r1;     
private StaticDelayDouble r2;    


public final short[] Tapschritte = 
{ 
    3,      5,      7,      11,     13,     17,     19,     23,     29,     31,     37,     // 11
    41,     43,     47,     53,     59,     61,     67,     71,     73,     79,     83,     // 22
    89,     97,     101,    103,    107,    109,    113,    127,    131,    137,    139,    // 33
    149,    151,    157,    163,    167,    173,    179,    181,    191,    193,    197,    // 44
    199,    211,    223,    227,    229,    233,    239,    241,    251,    257,    263,    // 55
    269,    271,    277,    281,    283,    293,    307,    311,    313,    317,    331,    // 66
    337,    347,    349,    353,    359,    367,    373,    379,    383,    389,    397,    // 77
    401,    409,    419,    421,    431,    433,    439,    443,    449,    457,    461,    // 88
    463,    467,    479,    487,    491,    499,    503,    509,    521,    523,    541,    // 99
    547,    557,    563,    569,    571,    577,    587,    593,    599,    601,    607,    // 110
    613,    617,    619,    631,    641,    643,    647,    653,    659,    661,    673,    // 121
    677,    683,    691,    701,    709,    719,    727,    733,    739,    743,    751,    // 132
    757,    761,    769,    773,    787,    797,    809,    811,    821,    823,    827,    // 143
    829,    839,    853,    857,    859,    863,    877,    881,    883,    887,    907,    // 154
    911,    919,    929,    937,    941,    947,    953,    967,    971,    977,    983,    // 165
    991,    997,    1009,   1013,   1019,   1021,   1031,   1033,   1039,   1049,   1051,   // 176
    1061,   1063,   1069,   1087,   1091,   1093,   1097,   1103,   1109,   1117,   1123,   // 187
    1129,   1151,   1153,   1163,   1171,   1181,   1187,   1193,   1201,   1213,   1217,   // 198
    1223,   1229,   1231,   1237,   1249,   1259,   1277,   1279,   1283,   1289,   1291,   // 209
    1297,   1301,   1303,   1307,   1319,   1321,   1327,   1361,   1367,   1373,   1381,   // 220
    1399,   1409,   1423,   1427,   1429,   1433,   1439,   1447,   1451,   1453,   1459,   // 231
    1471,   1481,   1483,   1487,   1489,   1493,   1499,   1511,   1523,   1531,   1543,   // 242
    1549,   1553,   1559,   1567,   1571,   1579,   1583,   1597,   1601,   1607,   1609,   // 253
    1613,   1619,   1621,   1627,   1637,   1657,   1663,   1667,   1669,   1693,   1697,   // 264
    1699,   1709,   1721,   1723,   1733,   1741,   1747,   1753,   1759,   1777,   1783,   // 275
    1787,   1789,   1801,   1811,   1823,   1831,   1847,   1861,   1867,   1871,   1873,   // 286
    1877,   1879,   1889,   1901,   1907,   1913,   1931,   1933,   1949,   1951,   1973,   // 297
    1979,   1987,   1993,   1997,   1999,   2003,   2011,   2017,   2027,   2029,   2039,   // 308
    2053,   2063,   2069,   2081,   2083,   2087,   2089,   2099,   2111,   2113,   2129,   // 319
    2131,   2137,   2141,   2143,   2153,   2161,   2179,   2203,   2207,   2213,   2221,   // 330
    2237,   2239,   2243,   2251,   2267,   2269,   2273,   2281,   2287,   2293,   2297,   // 341
    2309,   2311,   2333,   2339,   2341,   2347,   2351,   2357,   2371,   2377,   2381,   // 352
    2383,   2389,   2393,   2399,   2411,   2417,   2423,   2437,   2441,   2447,   2459,   // 363
    2467,   2473,   2477,   2503,   2521,   2531,   2539,   2543,   2549,   2551,   2557,   // 374
    2579,   2591,   2593,   2609,   2617,   2621,   2633,   2647,   2657,   2659,   2663,   // 385
    2671,   2677,   2683,   2687,   2689,   2693,   2699,   2707,   2711,   2713,   2719,   // 396
    2729,   2731,   2741,   2749,   2753,   2767,   2777,   2789,   2791,   2797,   2801,   // 407
    2803,   2819,   2833,   2837,   2843,   2851,   2857,   2861,   2879,   2887,   2897,   // 418
    2903,   2909,   2917,   2927,   2939,   2953,   2957,   2963,   2969,   2971,   2999,   // 429
    -1
};

public int prim(int n)
{
    if (n > 2998) return n;
    int letzter_Tapschritt = Tapschritte[0];
    int Tapschrittindex = 1;
    for (;;)
    {
        int dieser_Tapschritt = Tapschritte[Tapschrittindex];
        if (dieser_Tapschritt < 0) return n;
        if (dieser_Tapschritt > n)       
        {
            int diffm = n - letzter_Tapschritt;
            int diffp = dieser_Tapschritt - n;
            return diffm < diffp ? letzter_Tapschritt : dieser_Tapschritt;
        }
        letzter_Tapschritt = dieser_Tapschritt;
        Tapschrittindex++;
    }
}

private double freqValue = 500.0f;
private double bwValue   = 0.5f;
private int filtertype = 1;

private class RBJFilter
{
	// filter coeffs
	private float b0a0, b1a0, b2a0, a1a0, a2a0;
	private float next_b0a0, next_b1a0, next_b2a0, next_a1a0, next_a2a0;

	// in/out history
	private double ou1, ou2, in1, in2;

	public RBJFilter()
	{
		// reset filter coeffs
		b0a0 = b1a0 = b2a0 = a1a0 = a2a0 = 0.0f;
		next_b0a0 = next_b1a0 = next_b2a0 = next_a1a0 = next_a2a0 = 0.0f;
		
		// reset in/out history
		ou1 = ou2 = in1 = in2 = 0.0f;	
	}

	public double filter(double in0)
	{
		// filter
		double yn = b0a0 * in0 + b1a0 * in1 + b2a0 * in2 - a1a0 * ou1 - a2a0 * ou2;

		// push in/out buffers
		in2 = in1;
		in1 = in0;
		ou2 = ou1;
		ou1 = yn;

		// return output
		return yn;
	}
	
	void calculate(int type, double frequency, double q, double db_gain)
	{	
	   // temp coef vars
		double alpha, a0, a1, a2, b0, b1, b2;	
					
	   double A		   =	Math.pow(10.0f, (db_gain / 40.0f));
		double omega	=	2.0f * Math.PI * frequency / Values.SampleRate;
		double tsin	   =	Math.sin(omega);
		double tcos	   =	Math.cos(omega);
			
		//	if(q_is_bandwidth)
		alpha = tsin * Math.sinh(Math.log(2.0f) / 2.0f * q * omega / tsin);
		//		else
		// alpha = tsin / (2.0f * q);

		double beta	= Math.sqrt(A) / q;
		
		if (type == 1) // peaking
		{
		   b0 = 1.0f + alpha * A;
		   b1 = -2.0f * tcos;
		   b2 = 1.0f - alpha * A;
		   a0 = 1.0f + alpha / A;
		   a1 = -2.0f * tcos;
		   a2 = 1.0f - alpha / A;
		}
		else if (type == 0) // lowshelf
		{
		   b0 = A * ((A + 1.0f) - (A - 1.0f) * tcos + beta * tsin);
			b1 = 2.0f * A * ((A - 1.0f) - (A + 1.0f) * tcos);
			b2 = A * ((A + 1.0f) - (A - 1.0f) * tcos - beta * tsin);
			a0 = (A + 1.0f) + (A - 1.0f) * tcos + beta * tsin;
			a1 = -2.0f * ((A - 1.0f) + (A + 1.0f) * tcos);
			a2 = (A + 1.0f) + (A - 1.0f) * tcos - beta * tsin;
      }
      else // if (type == 2) // hishelf
		{
		   b0 = A * ((A + 1.0f) + (A - 1.0f) * tcos + beta * tsin);
			b1 = -2.0f * A * ((A - 1.0f) + (A + 1.0f) * tcos);
			b2 = A * ((A + 1.0f) + (A - 1.0f) * tcos - beta * tsin);
			a0 = (A + 1.0f)-(A - 1.0f) * tcos + beta * tsin;
			a1 = 2.0f * ((A-1.0f) - (A + 1.0f) * tcos);
			a2 = (A + 1.0f) - (A - 1.0f) * tcos - beta * tsin;
		}
		
		// set filter coeffs
		
		next_b0a0 = (float) (b0 / a0);
		next_b1a0 = (float) (b1 / a0);
		next_b2a0 = (float) (b2 / a0);
		next_a1a0 = (float) (a1 / a0);
		next_a2a0 = (float) (a2 / a0);
	}
	
	public void aktualisieren()
	{
      b0a0 = next_b0a0;
      b1a0 = next_b1a0;
      b2a0 = next_b2a0;
      a1a0 = next_a1a0;
		a2a0 = next_a2a0;
	}

};

RBJFilter MyRBJFilter = new RBJFilter();

private double asFilterHertz(double position)
{
   return 200.0f + 1800.0f * position;
}

private double asBwIndex(double position)
{
   return 0.05f + 0.95f * position;
}

private double freqPosition = 0.0f;
private double bwPosition = 0.0f;

private double freqModulation = 0.0f;
private double freqModulationHist = 0.0f;

private double bwModulation = 0.0f;
private double bwModulationHist = 0.0f;

private final float maxInertializationStep = 0.1f;

private void recalculateFilter(int filtertype)
{
   double freqModulationDifference = freqModulation - freqModulationHist;
   freqModulationDifference = Math.max(-maxInertializationStep, Math.min(maxInertializationStep, freqModulationDifference));
   freqModulationHist = freqModulationHist + freqModulationDifference;
   
   double newModulatedFreqPosition = Math.max(0.0f, Math.min(1.0f, freqPosition + freqModulationHist));

   double bwModulationDifference = bwModulation - bwModulationHist;
   bwModulationDifference = Math.max(-maxInertializationStep, Math.min(maxInertializationStep, bwModulationDifference));
   bwModulationHist = bwModulationHist + bwModulationDifference;
   
   double newModulatedBwPosition = Math.max(0.0f, Math.min(1.0f, bwPosition + bwModulationHist));

   freqValue = asFilterHertz(newModulatedFreqPosition);
   bwValue   = asBwIndex(newModulatedBwPosition);
   
   switch (filtertype)
   {
      case 1:
      gainCorrection = 1.0f; 
      break;

      case 0: // Lowshelf
      gainCorrection = 0.5f + 0.05f * (float) (newModulatedFreqPosition * newModulatedBwPosition); 
      break;
      
      default:
      gainCorrection = 0.55f + 0.05f * (float) ((1 - newModulatedFreqPosition) * newModulatedBwPosition); 
   }
   
   MyRBJFilter.calculate(filtertype, freqValue, bwValue, 14);
}

class DCBlock
{
   double dcspeed, dcpos = 0.0f;
	
	public double process(double x)
	{
      dcspeed += (x - dcpos) * 0.000004567f;
      dcpos += dcspeed;
      dcspeed *= 0.96f;
      return x - dcpos;
	}
};
	
DCBlock blockDCL = new DCBlock();
DCBlock blockDCR = new DCBlock();

private double REVLIMIT(double X) 
   { 
      return Math.max(-5.0f, Math.min(5.0f, X)); 
   }

private double dB2Amp(double dB)
{
   return Math.pow(10, dB / 20);
}

private float gainCorrection = 0.5f;

private double[] onePoleHist = new double[36];
private float onePoleA = 0.5f;
private float onePoleB = 0.5f;

private class OnePole
{
   private double a, b;
   private double output;
   private double PoleHist;
   // private boolean wurde_zurueckgesetzt;

   // public void zuruecksetzen() 
   // { 
   //    output = 0.0; 
   //    wurde_zurueckgesetzt = true;
   // }

   OnePole()
   { 
      PoleHist = output = 0.0f;
      a = 0.5f; b = 0.5f;
      // zuruecksetzen();
   }

   private void setzePol(double Value)
   {
      // if (wurde_zurueckgesetzt)
      // {
      //    wurde_zurueckgesetzt = false;
      //    PolHist = thePole;
      // }
      // else
      // {
      double thePole = /* 0.1f + 0.9f * */ Value;
      thePole *= thePole;
      thePole *= thePole;
      PoleHist = 0.8f * PoleHist + 0.2f * thePole;
      // }
      a = PoleHist; b = 1.0f - a; 
   }
/*
   public void setzeFilterLP(double frequency)
   {
      double w0 = 2.0f * Math.PI * (frequency / Values.SampleRate);
      setzePol(w0 / (w0 + 1));
   }
*/
   public double prozessiere(double input)
   {
      output = input * a + output * b; 
      return output;
   }
};

/*
private double toOnePoleFreq(double value)
{
   return 20 + 7980 * value;
}
*/

/*

extern short Tapschritte[];
int prim(int);








#include "../Klangquellen.hpp"
#include "../../Parameter.hpp"
#include "Delays.hpp"
#include "../Filter/Butterworth.hpp"
#include "../Filter/Phaser.hpp"
#include "../Filter/OneZero.h"
//#include "../../DSP/CS/Spat3D.h"

class VorlageFDNReverb : public Plugin
{
    protected:
    bool    neupuffern;
    int     alte_Groesse;
    double  lastout;

    intParam* paraPraeDamp;
    intParam* Groesse;
    intParam* paraDecay;
    intParam* Mix;
    intParam* HFDamp;
    intParam* LFDamp;
    intParam* paraGain;

    float Nassanteil;

    ButterworthLP           Filter;
    StatischesDelay*        r1;     
    StatischesDelay*        r2;     
    AllpassDelay            apL;
    AllpassDelay            apR;

    OneZero KorrektorL;
    OneZero KorrektorR;

    virtual void neue_Pufferlaengen() = 0;
    
    virtual float maxdly() = 0;

    void parametriere();

    public:
    VorlageFDNReverb(Plugininfo* pi);
    VorlageFDNReverb(int);
    virtual ~VorlageFDNReverb();
};

class FDN18Hall : public VorlageFDNReverb
{
    private:
    double rout[18];

    protected:
    StatischesDelay* r[18];
    virtual void neue_Pufferlaengen();

    virtual float maxdly() { return 0.056; };
    
    public:
    virtual const char* ermittle_Namen() { return "MDN18"; };
    virtual const char* ermittle_langen_Drucknamen() { return "Small Plate Reverb"; };
    virtual const char* ermittle_kurzen_Drucknamen() { return "Plate1"; };

    virtual bool kann_StereoDoubles_modifizieren() const { return true; }
    
    FDN18Hall(Plugininfo* pi);
    FDN18Hall(int);
    virtual ~FDN18Hall();
    virtual void modifiziere_StereoDoubles(double*, int);

    virtual void fluten() {};
    virtual void ticken(int) {};
};

class FDN36Hall : public VorlageFDNReverb
{
    private:
    double rout[36];

    protected:
    StatischesDelay* r[36];
    virtual void neue_Pufferlaengen();

    virtual float maxdly() { return 0.076; };
    
    public:
    virtual const char* ermittle_Namen() { return "MDN36"; };
    virtual const char* ermittle_langen_Drucknamen() { return "Medium Plate Reverb"; };
    virtual const char* ermittle_kurzen_Drucknamen() { return "Plate2"; };

    virtual bool kann_StereoDoubles_modifizieren() const { return true; }      

    FDN36Hall(Plugininfo* pi);
    FDN36Hall(int);
    virtual ~FDN36Hall();
    void modifiziere_StereoDoubles(double*, int);

    virtual void fluten() {};
    virtual void ticken(int) {};
};

class FDN54Hall : public VorlageFDNReverb
{
    private:
    double rout[54];

    protected:
    StatischesDelay* r[54];
    virtual void neue_Pufferlaengen();

    virtual float maxdly() { return 0.086; };
    
    public:
    virtual const char* ermittle_Namen() { return "MDN54"; };
    virtual const char* ermittle_langen_Drucknamen() { return "Large Plate Reverb"; };
    virtual const char* ermittle_kurzen_Drucknamen() { return "Plate3"; };

    virtual bool kann_StereoDoubles_modifizieren() const { return true; }

    FDN54Hall(Plugininfo* pi);
    FDN54Hall(int);
    virtual ~FDN54Hall();
    void modifiziere_StereoDoubles(double*, int);

    virtual void fluten() {};
    virtual void ticken(int) {};
};

// Delayeffekte.cpp

#include "Delayeffekte.hpp"
#include "Taps.hpp"

extern "C"
{
	#include "../../../../C-Includes/Param-Defs.h"
};

inline double REVLIMIT(double X) { return maxmin(-2.0f, 2.0f, X); };

inline double DezibelZuAmp(double d)
{
    return pow(10.0, (d / 20.0));
};

VorlageFDNReverb::VorlageFDNReverb(Plugininfo* pi) : Plugin(pi) 
{ 
	pi->Modultyp = VERHALLER;
	r1 = r2 = NULL; 
};

VorlageFDNReverb::VorlageFDNReverb(int sr) : Plugin(sr)
{
	MeinModell = Normaleffekt;

    r1 = new StatischesDelay(211, Samplerate);
    r2 = new StatischesDelay(179, Samplerate);

    Parameter_anhaengen(paraPraeDamp = new intParam("PreDamp", PK_NORMAL, 0, 1000, " %", 1));
    Parameter_anhaengen(Groesse = new intParam("RoomSize", PK_NORMAL, 0, 1000, " %", 1));
    Parameter_anhaengen(paraDecay = new intParam("DecayTime", PK_NORMAL, 0, 1000, " %", 1));
    Parameter_anhaengen(Mix = new intParam("Wet-Mix", PK_NORMAL, 0, 1000, " %", 1));
    Parameter_anhaengen(HFDamp = new intParam("HFDamp", PK_NORMAL, 0, 1000, " %", 1));
    Parameter_anhaengen(LFDamp = new intParam("LFDamp", PK_NORMAL, 0, 1000, " %", 1));
    Parameter_anhaengen(paraGain = new intParam("OutputGain", PK_NORMAL, -900, 100, " dB", 1));
    paraPraeDamp->setze_Defaultwert(500);
    Groesse->setze_Defaultwert(500);
    paraDecay->setze_Defaultwert(500);
    Mix->setze_Defaultwert(100);
    HFDamp->setze_Defaultwert(500);
    LFDamp->setze_Defaultwert(500);
    paraGain->setze_Defaultwert(0);

    alte_Groesse = 0;
    lastout = 0.0f;
}

VorlageFDNReverb::~VorlageFDNReverb()
{
	if (r1) delete r1; 
	if (r2) delete r2;
}

void VorlageFDNReverb::parametriere()
{
    Nassanteil = 0.001f * fi2d(Mix->filtern_und_auslesen());
    
    float f = 0.5f * 0.001f * LFDamp->filtern_und_auslesen();
    KorrektorL.setzeFilter(f);
    KorrektorR.setzeFilter(f);

    Filter.SetzeFilter(0.5f + 0.4f * (0.001f * paraPraeDamp->filtern_und_auslesen()));
    Filter.coeffiziere(Samplerate);
    apL.Delay(0.99f);
    apR.Delay(0.99f);

    if (alte_Groesse != Groesse->ermitteln())
    {
        alte_Groesse = Groesse->ermitteln();
        neupuffern = true;
    }
}

****************************************************************************

static const float FDNDiff = 0.96f;

FDN18Hall::FDN18Hall(Plugininfo* pi) : VorlageFDNReverb(pi) { for (int i = 0; i < 18; i++) r[i] = NULL; };

FDN18Hall::FDN18Hall(int sr) : VorlageFDNReverb(sr)
{
    for (int i = 0; i < 18; i++) 
    {
        rout[i] = 0.0;
        r[i] = new StatischesDelay(Tapschritte[i * 12 + 40], Samplerate);
    }
}

FDN18Hall::~FDN18Hall()
{
    for (int i = 0; i < 18; i++)
    {
        if (r[i]) delete r[i];
    }
}

void FDN18Hall::neue_Pufferlaengen()
{
    for (int i = 0; i < 18; i++) r[i]->SetzeDelayProzent(0.001f * Groesse->ermittle_Wert(0));
}

void FDN18Hall::modifiziere_StereoDoubles(double* Quellpuffer, int Sampleanzahl)
{
    parametriere();
    
    if (neupuffern)
    {
        neue_Pufferlaengen();
        neupuffern = false;
    }

    double* Lesezeiger      = Quellpuffer;
    double* Schreibzeiger   = Quellpuffer;

    float f = -2.0f / 18.0f;
    float d = 0.001f * paraDecay->filtern_und_auslesen();
    float g = DezibelZuAmp(0.1f * paraGain->filtern_und_auslesen());
    float n = g * (Nassanteil * (0.9f - (d * 0.75f)));
    float t = g * (1 - Nassanteil);
    float fpp = (0.001f * HFDamp->filtern_und_auslesen()) * 0.9f;
    float fmp = 1 - fpp;
    float dec = 0.9f + d * maxdly();

    for (int i = Sampleanzahl; i > 0; i--)
    {
        register double SampleL, SampleR;
        SampleL = REVLIMIT(*Lesezeiger++);
        SampleR = REVLIMIT(*Lesezeiger++);

        register double SampleLR = add_dc(SampleL + SampleR) * 0.5f;
        SampleLR = Filter.prozessiereSample(SampleLR);

        register double temp = SampleLR + lastout * f;
        for (int j = 0; j < 18; j++) { r[j]->schreiben((temp + rout[j]) * dec); }
        
        double AusgabeL;
        double AusgabeR;
        rout[0] = r[0]->lesen(); AusgabeL = rout[0];
        rout[1] = r[1]->lesen(); AusgabeR = rout[1];
        for (int j = 2; j < 18; j += 2) { rout[j] = r[j]->lesen(); AusgabeL += rout[j]; }
        for (int j = 3; j < 18; j += 2) { rout[j] = r[j]->lesen(); AusgabeR += rout[j]; }

        AusgabeL = KorrektorL.prozessiereSample(AusgabeL);
        AusgabeR = KorrektorR.prozessiereSample(AusgabeR);

        lastout = fmp * (AusgabeL + AusgabeR) + fpp * lastout;

        r1->schreiben(AusgabeL);
        r2->schreiben(AusgabeR); 
        AusgabeL = apL.prozessiere(r1->lesen());
        AusgabeR = apR.prozessiere(r2->lesen());

        *Schreibzeiger++ = REVLIMIT(SampleL * t + AusgabeL * n);
        *Schreibzeiger++ = REVLIMIT(SampleR * t + AusgabeR * n);
    }
}

Plugin* neuer_FDN18Hall(int sr) { return (Plugin*) new FDN18Hall(sr); };
Plugin* neuer_FDN18Hall(Plugininfo* pi) { return (Plugin*) new FDN18Hall(pi); };

************************************************************************************** 

FDN36Hall::FDN36Hall(Plugininfo* pi) : VorlageFDNReverb(pi) { for (int i = 0; i < 36; i++) r[i] = NULL; };

FDN36Hall::FDN36Hall(int sr) : VorlageFDNReverb(sr)
{
    for (int i = 0; i < 36; i++)
    {
        r[i] = new StatischesDelay(Tapschritte[i * 6 + 60], Samplerate);
        rout[i] = 0.0;
    }
}

FDN36Hall::~FDN36Hall()
{
    for (int i = 0; i < 36; i++)
    {
        if (r[i]) delete r[i];
    }
}

void FDN36Hall::neue_Pufferlaengen()
{
    for (int i = 0; i < 36; i++) r[i]->SetzeDelayProzent(0.001f * Groesse->ermittle_Wert(0));
}

void FDN36Hall::modifiziere_StereoDoubles(double* Quellpuffer, int Sampleanzahl)
{
    parametriere();
    
    if (neupuffern)
    {
        neue_Pufferlaengen();
        neupuffern = false;
    }

    double SampleL, SampleR;

    double* Lesezeiger      = Quellpuffer;
    double* Schreibzeiger   = Quellpuffer;
    
    float f = -2.0 / 36.0;
    float d = 0.001f * paraDecay->filtern_und_auslesen();
    float g = DezibelZuAmp(0.1f * paraGain->filtern_und_auslesen());
    float n = g * (Nassanteil * (0.9f - (d * 0.75f)));
    float t = g * (1 - Nassanteil);
    float fpp = (0.001f * HFDamp->filtern_und_auslesen()) * 0.9f;
    float fmp = 1 - fpp;
    float dec = 0.9 + d * maxdly();

    for (int i = Sampleanzahl; i > 0; i--)
    {
        SampleL = REVLIMIT(*Lesezeiger++);
        SampleR = REVLIMIT(*Lesezeiger++);

        double SampleLR = add_dc(SampleL + SampleR) * 0.5;
        SampleLR = Filter.prozessiereSample(SampleLR);

        double temp = SampleLR + lastout * f;
        for (int j = 0; j < 36; j++) r[j]->schreiben((temp + rout[j]) * dec);
        
        double AusgabeL;
        double AusgabeR;
        rout[0] = r[0]->lesen(); AusgabeL = rout[0];
        rout[1] = r[1]->lesen(); AusgabeR = rout[1];
        for (int j = 2; j < 36; j += 2) { rout[j] = r[j]->lesen(); AusgabeL += rout[j]; }
        for (int j = 3; j < 36; j += 2) { rout[j] = r[j]->lesen(); AusgabeR += rout[j]; }

        AusgabeL = KorrektorL.prozessiereSample(AusgabeL);
        AusgabeR = KorrektorR.prozessiereSample(AusgabeR);

        lastout = fmp * (AusgabeL + AusgabeR) + fpp * lastout;

        r1->schreiben(AusgabeL);
        r2->schreiben(AusgabeR); 
        AusgabeL = apL.prozessiere(r1->lesen());
        AusgabeR = apR.prozessiere(r2->lesen());

        *Schreibzeiger++ = REVLIMIT(SampleL * t + AusgabeL * n);
        *Schreibzeiger++ = REVLIMIT(SampleR * t + AusgabeR * n);
    }
}

Plugin* neuer_FDN36Hall(int sr) { return (Plugin*) new FDN36Hall(sr); };
Plugin* neuer_FDN36Hall(Plugininfo* pi) { return (Plugin*) new FDN36Hall(pi); };

 ****************************************************************************  

FDN54Hall::FDN54Hall(Plugininfo* pi) : VorlageFDNReverb(pi) { for (int i = 0; i < 54; i++) r[i] = NULL; };

FDN54Hall::FDN54Hall(int sr) : VorlageFDNReverb(sr)
{
    for (int i = 0; i < 54; i++)
    {
        r[i] = new StatischesDelay(Tapschritte[i * 5 + 150], Samplerate);
        rout[i] = 0.0;
    }
}

FDN54Hall::~FDN54Hall()
{
    for (int i = 0; i < 54; i++)
    {
        if (r[i]) delete r[i];
    }
}

void FDN54Hall::neue_Pufferlaengen()
{
    for (int i = 0; i < 54; i++) r[i]->SetzeDelayProzent(0.001f * Groesse->ermittle_Wert(0));
}

void FDN54Hall::modifiziere_StereoDoubles(double* Quellpuffer, int Sampleanzahl)
{
    parametriere();

    if (neupuffern) { neue_Pufferlaengen(); neupuffern = false; }

    double SampleL, SampleR;

    double* Lesezeiger      = Quellpuffer;
    double* Schreibzeiger   = Quellpuffer;

    float f = -2.0f / 54.0f;
    float d = 0.001f * paraDecay->filtern_und_auslesen();
    float g = DezibelZuAmp(0.1f * paraGain->filtern_und_auslesen());
    float n = g * (Nassanteil * (0.9f - (d * 0.75f)));
    float t = g * (1 - Nassanteil);
    float fpp = (0.001f * HFDamp->filtern_und_auslesen())* 0.9f;
    float fmp = 1 - fpp;
    float dec = 0.9f + d * maxdly();

    while (--Sampleanzahl >= 0)
    {
        SampleL = REVLIMIT(*Lesezeiger++);
        SampleR = REVLIMIT(*Lesezeiger++);

        double SampleLR = add_dc(SampleL + SampleR) * 0.5;
        SampleLR = Filter.prozessiereSample(SampleLR);

        double temp = SampleLR + lastout * f;
        for (int j = 0; j < 54; j++) r[j]->schreiben((temp + rout[j]) * dec);

        double AusgabeL, AusgabeR;
        rout[0] = r[0]->lesen(); AusgabeL = rout[0];
        rout[1] = r[1]->lesen(); AusgabeR = rout[1];
        for (int i = 2; i < 54; i += 2)
        {
            rout[i] = r[i]->lesen(); AusgabeL += rout[i++];
        }
        for (int i = 3; i < 54; i += 2)
        {
            rout[i] = r[i]->lesen(); AusgabeR += rout[i++];
        }

        AusgabeL = KorrektorL.prozessiereSample(AusgabeL);
        AusgabeR = KorrektorR.prozessiereSample(AusgabeR);

        lastout = fmp * (AusgabeL + AusgabeR) + fpp * lastout;

        r1->schreiben(AusgabeL);
        r2->schreiben(AusgabeR); 
        AusgabeL = apL.prozessiere(r1->lesen());
        AusgabeR = apR.prozessiere(r2->lesen());

        *Schreibzeiger++ = REVLIMIT(SampleL * t + AusgabeL * n);
        *Schreibzeiger++ = REVLIMIT(SampleR * t + AusgabeR * n);
    }
}

Plugin* neuer_FDN54Hall(int sr) { return (Plugin*) new FDN54Hall(sr); };
Plugin* neuer_FDN54Hall(Plugininfo* pi) { return (Plugin*) new FDN54Hall(pi); };



0 ------------------------------------------------------------------- 259
                           (129 || 130) 
. (3, 3)                                                     (256, 3)
. (3, 30)                                                    (256, 30)
. (3, 33)------------------(128, 33) (131, 33) --------------(256, 339
.
.
.
. (3,98) ----------------- (128, 98)
. (3, 101)
.
.
.
.
.
.
.
.
.
.
.
.
.
.                                                     (131, 306)
. (3, 357)                                            (131, 357)
360-------------------------------------------------------------------259

*/

//[/user-code-and-variables]
}

 