package com.makemoremoney.oscillatormodule4a_v3;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here

import com.makemoremoney.ringbufferfloatclass.*;
import com.makemoremoney.triplemacrooscillatorframeworkclass.*;

import com.makemoremoney.rendererclass.*;
import com.makemoremoney.phasedistortionrendererclass.PhaseDistortionRenderer;
import com.makemoremoney.sinetrianglerendererclass.SineTriangleRenderer;
import com.makemoremoney.vosimrendererclass.VOSIMRenderer;
import com.makemoremoney.formanticrendererclass.FormanticRenderer;
import com.makemoremoney.harmonicsrendererclass.HarmonicsRenderer;
import com.makemoremoney.phmrendererclass.PhMRenderer;
import com.makemoremoney.feedbackphmrendererclass.FeedbackPhMRenderer;
import com.makemoremoney.chaoticfeedbackphmrendererclass.ChaoticFeedbackPhMRenderer;
import com.makemoremoney.filterednoiserendererclass.FilteredNoiseRenderer;
import com.makemoremoney.twinpeaksnoiserendererclass.TwinPeaksNoiseRenderer;
import com.makemoremoney.particlenoiserendererclass.ParticleNoiseRenderer;
import com.makemoremoney.akkordeclass.*;


import com.makemoremoney.dsputilitiesclass.*;
import com.makemoremoney.sceneselectorclass.*;

import java.util.Properties;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
//[/user-imports]


public class pyramidoscillator_a_v3 extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

@SuppressWarnings("this-escape") 
public pyramidoscillator_a_v3( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Equilbrium Pyramid III", ModuleType.ModuleType_Oscillators, 4.4 );

   InitializeControls();
   InitializeControls2();


   canBeBypassed = false;
   SetSkin( "1de59576f458445f8900b5590df9cbbe" );
}

void InitializeControls()
{

   rectangle4 = new VoltageRectangle( "rectangle4", "rectangle4", this );
   AddComponent( rectangle4 );
   rectangle4.SetWantsMouseNotifications( false );
   rectangle4.SetPosition( 0, 1 );
   rectangle4.SetSize( 316, 357 );
   rectangle4.SetRectangleColor( new Color( 165, 114, 79, 169 ) );
   rectangle4.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle4.SetBorderSize( 0 );
   rectangle4.SetCornerSize( 0 );

   rectangle3 = new VoltageRectangle( "rectangle3", "rectangle3", this );
   AddComponent( rectangle3 );
   rectangle3.SetWantsMouseNotifications( false );
   rectangle3.SetPosition( 136, 61 );
   rectangle3.SetSize( 44, 44 );
   rectangle3.SetRectangleColor( new Color( 165, 165, 165, 114 ) );
   rectangle3.SetBorderColor( new Color( 214, 197, 197, 255 ) );
   rectangle3.SetBorderSize( 1 );
   rectangle3.SetCornerSize( 0 );

   ellipse1 = new VoltageEllipse( "ellipse1", "ellipse1", this );
   AddComponent( ellipse1 );
   ellipse1.SetWantsMouseNotifications( false );
   ellipse1.SetPosition( 165, 70 );
   ellipse1.SetSize( 13, 13 );
   ellipse1.SetEllipseColor( new Color( 0, 0, 0, 160 ) );
   ellipse1.SetBorderColor( new Color( 0, 0, 0, 192 ) );
   ellipse1.SetBorderSize( 2 );

   ellipse0 = new VoltageEllipse( "ellipse0", "ellipse0", this );
   AddComponent( ellipse0 );
   ellipse0.SetWantsMouseNotifications( false );
   ellipse0.SetPosition( 159, 71 );
   ellipse0.SetSize( 14, 14 );
   ellipse0.SetEllipseColor( new Color( 255, 255, 255, 160 ) );
   ellipse0.SetBorderColor( new Color( 0, 0, 0, 192 ) );
   ellipse0.SetBorderSize( 2 );

   rectangle5 = new VoltageRectangle( "rectangle5", "rectangle5", this );
   AddComponent( rectangle5 );
   rectangle5.SetWantsMouseNotifications( false );
   rectangle5.SetPosition( 18, 275 );
   rectangle5.SetSize( 280, 31 );
   rectangle5.SetRectangleColor( new Color( 127, 127, 127, 79 ) );
   rectangle5.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle5.SetBorderSize( 0 );
   rectangle5.SetCornerSize( 0 );

   sceneMarker6 = new VoltageRectangle( "rectangle14", "Scene Marker 6", this );
   AddComponent( sceneMarker6 );
   sceneMarker6.SetWantsMouseNotifications( false );
   sceneMarker6.SetPosition( 219, 279 );
   sceneMarker6.SetSize( 23, 23 );
   sceneMarker6.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker6.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker6.SetBorderSize( 1 );
   sceneMarker6.SetCornerSize( 0 );

   sceneSelectJack = new VoltageAudioJack( "SceneSelect", "Scene Select", this, JackType.JackType_AudioInput );
   AddComponent( sceneSelectJack );
   sceneSelectJack.SetWantsMouseNotifications( false );
   sceneSelectJack.SetPosition( 32, 278 );
   sceneSelectJack.SetSize( 25, 25 );
   sceneSelectJack.SetSkin( "Jack Round Mint Ring" );

   textLabelClock_2 = new VoltageLabel( "textLabelClock_2", "textLabelClock_2", this, "Scene Select" );
   AddComponent( textLabelClock_2 );
   textLabelClock_2.SetWantsMouseNotifications( false );
   textLabelClock_2.SetPosition( 57, 274 );
   textLabelClock_2.SetSize( 46, 31 );
   textLabelClock_2.SetEditable( false, false );
   textLabelClock_2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelClock_2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelClock_2.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelClock_2.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelClock_2.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelClock_2.SetBorderSize( 1 );
   textLabelClock_2.SetMultiLineEdit( true );
   textLabelClock_2.SetIsNumberEditor( false );
   textLabelClock_2.SetNumberEditorRange( 0, 100 );
   textLabelClock_2.SetNumberEditorInterval( 1 );
   textLabelClock_2.SetNumberEditorUsesMouseWheel( false );
   textLabelClock_2.SetHasCustomTextHoverColor( false );
   textLabelClock_2.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelClock_2.SetFont( "Arial", 12, false, false );

   sceneMarker2 = new VoltageRectangle( "rectangle10", "Scene Marker 2", this );
   AddComponent( sceneMarker2 );
   sceneMarker2.SetWantsMouseNotifications( false );
   sceneMarker2.SetPosition( 127, 279 );
   sceneMarker2.SetSize( 23, 23 );
   sceneMarker2.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker2.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker2.SetBorderSize( 1 );
   sceneMarker2.SetCornerSize( 0 );

   sceneMarker8 = new VoltageRectangle( "rectangle16", "Scene Marker 8", this );
   AddComponent( sceneMarker8 );
   sceneMarker8.SetWantsMouseNotifications( false );
   sceneMarker8.SetPosition( 265, 279 );
   sceneMarker8.SetSize( 23, 23 );
   sceneMarker8.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker8.SetBorderColor( new Color( 244, 52, 14, 2 ) );
   sceneMarker8.SetBorderSize( 1 );
   sceneMarker8.SetCornerSize( 0 );

   sceneMarker5 = new VoltageRectangle( "rectangle13", "Scene Marker 5", this );
   AddComponent( sceneMarker5 );
   sceneMarker5.SetWantsMouseNotifications( false );
   sceneMarker5.SetPosition( 196, 279 );
   sceneMarker5.SetSize( 23, 23 );
   sceneMarker5.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker5.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker5.SetBorderSize( 1 );
   sceneMarker5.SetCornerSize( 0 );

   sceneMarker4 = new VoltageRectangle( "rectangle12", "Scene Marker 4", this );
   AddComponent( sceneMarker4 );
   sceneMarker4.SetWantsMouseNotifications( false );
   sceneMarker4.SetPosition( 173, 279 );
   sceneMarker4.SetSize( 23, 23 );
   sceneMarker4.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker4.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker4.SetBorderSize( 1 );
   sceneMarker4.SetCornerSize( 0 );

   sceneMarker3 = new VoltageRectangle( "rectangle11", "Scene Marker 3", this );
   AddComponent( sceneMarker3 );
   sceneMarker3.SetWantsMouseNotifications( false );
   sceneMarker3.SetPosition( 150, 279 );
   sceneMarker3.SetSize( 23, 23 );
   sceneMarker3.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker3.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker3.SetBorderSize( 1 );
   sceneMarker3.SetCornerSize( 0 );

   sceneMarker1 = new VoltageRectangle( "rectangle9", "Scene Marker 1", this );
   AddComponent( sceneMarker1 );
   sceneMarker1.SetWantsMouseNotifications( false );
   sceneMarker1.SetPosition( 104, 279 );
   sceneMarker1.SetSize( 23, 23 );
   sceneMarker1.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker1.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker1.SetBorderSize( 1 );
   sceneMarker1.SetCornerSize( 0 );

   sceneMarker7 = new VoltageRectangle( "rectangle15", "Scene Marker 7", this );
   AddComponent( sceneMarker7 );
   sceneMarker7.SetWantsMouseNotifications( false );
   sceneMarker7.SetPosition( 242, 279 );
   sceneMarker7.SetSize( 23, 23 );
   sceneMarker7.SetRectangleColor( new Color( 127, 127, 127, 130 ) );
   sceneMarker7.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker7.SetBorderSize( 1 );
   sceneMarker7.SetCornerSize( 0 );

   textLabel19 = new VoltageLabel( "textLabel19", "textLabel19", this, "FM" );
   AddComponent( textLabel19 );
   textLabel19.SetWantsMouseNotifications( false );
   textLabel19.SetPosition( 38, 343 );
   textLabel19.SetSize( 72, 14 );
   textLabel19.SetEditable( false, false );
   textLabel19.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel19.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel19.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel19.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel19.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel19.SetBorderSize( 1 );
   textLabel19.SetMultiLineEdit( false );
   textLabel19.SetIsNumberEditor( false );
   textLabel19.SetNumberEditorRange( 0, 100 );
   textLabel19.SetNumberEditorInterval( 1 );
   textLabel19.SetNumberEditorUsesMouseWheel( false );
   textLabel19.SetHasCustomTextHoverColor( false );
   textLabel19.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel19.SetFont( "<Sans-Serif>", 12, false, false );

   Interval1Knob = new VoltageKnob( "knob1", "Interval Osc 1", this, -12.0, 12.0, 0.0 );
   AddComponent( Interval1Knob );
   Interval1Knob.SetWantsMouseNotifications( false );
   Interval1Knob.SetPosition( 135, 113 );
   Interval1Knob.SetSize( 46, 46 );
   Interval1Knob.SetSkin( "Classic Gold" );
   Interval1Knob.SetRange( -12.0, 12.0, 0.0, false, 0 );
   Interval1Knob.SetKnobParams( 215, 145 );
   Interval1Knob.DisplayValueInPercent( false );
   Interval1Knob.SetKnobAdjustsRing( true );

   Interval3Knob = new VoltageKnob( "knob2", "Interval Osc 3", this, -12.0, 12.0, 0.0 );
   AddComponent( Interval3Knob );
   Interval3Knob.SetWantsMouseNotifications( false );
   Interval3Knob.SetPosition( 266, 4 );
   Interval3Knob.SetSize( 46, 46 );
   Interval3Knob.SetSkin( "Classic Gold" );
   Interval3Knob.SetRange( -12.0, 12.0, 0.0, false, 0 );
   Interval3Knob.SetKnobParams( 215, 145 );
   Interval3Knob.DisplayValueInPercent( false );
   Interval3Knob.SetKnobAdjustsRing( true );

   Interval2Knob = new VoltageKnob( "knob3", "Interval Osc 2", this, -12.0, 12.0, 0.0 );
   AddComponent( Interval2Knob );
   Interval2Knob.SetWantsMouseNotifications( false );
   Interval2Knob.SetPosition( 4, 4 );
   Interval2Knob.SetSize( 46, 46 );
   Interval2Knob.SetSkin( "Classic Gold" );
   Interval2Knob.SetRange( -12.0, 12.0, 0.0, false, 0 );
   Interval2Knob.SetKnobParams( 215, 145 );
   Interval2Knob.DisplayValueInPercent( false );
   Interval2Knob.SetKnobAdjustsRing( true );

   resoXModAmt = new VoltageKnob( "knob6", "A X Mod Amount", this, 0.0, 1.0, 0.5 );
   AddComponent( resoXModAmt );
   resoXModAmt.SetWantsMouseNotifications( false );
   resoXModAmt.SetPosition( 40, 177 );
   resoXModAmt.SetSize( 26, 26 );
   resoXModAmt.SetSkin( "Plastic Cream" );
   resoXModAmt.SetRange( 0.0, 1.0, 0.5, false, 0 );
   resoXModAmt.SetKnobParams( 215, 145 );
   resoXModAmt.DisplayValueInPercent( true );
   resoXModAmt.SetKnobAdjustsRing( true );

   shapeXModAmt = new VoltageKnob( "knob8", "B X Mod Amount", this, 0.0, 1.0, 0.5 );
   AddComponent( shapeXModAmt );
   shapeXModAmt.SetWantsMouseNotifications( false );
   shapeXModAmt.SetPosition( 198, 202 );
   shapeXModAmt.SetSize( 26, 26 );
   shapeXModAmt.SetSkin( "Plastic Cream" );
   shapeXModAmt.SetRange( 0.0, 1.0, 0.5, false, 0 );
   shapeXModAmt.SetKnobParams( 215, 145 );
   shapeXModAmt.DisplayValueInPercent( true );
   shapeXModAmt.SetKnobAdjustsRing( true );

   shapeYModAmt = new VoltageKnob( "knob9", "B Y Mod Amount", this, 0.0, 1.0, 0.5 );
   AddComponent( shapeYModAmt );
   shapeYModAmt.SetWantsMouseNotifications( false );
   shapeYModAmt.SetPosition( 250, 177 );
   shapeYModAmt.SetSize( 26, 26 );
   shapeYModAmt.SetSkin( "Plastic Cream" );
   shapeYModAmt.SetRange( 0.0, 1.0, 0.5, false, 0 );
   shapeYModAmt.SetKnobParams( 215, 145 );
   shapeYModAmt.DisplayValueInPercent( true );
   shapeYModAmt.SetKnobAdjustsRing( true );

   pitchInput = new VoltageAudioJack( "inputJack2", "Pitch CV", this, JackType.JackType_AudioInput );
   AddComponent( pitchInput );
   pitchInput.SetWantsMouseNotifications( false );
   pitchInput.SetPosition( 8, 313 );
   pitchInput.SetSize( 25, 25 );
   pitchInput.SetSkin( "Jack Round Green Ring" );

   outputJack_1 = new VoltageAudioJack( "outputJack_1", "outputJack_1", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack_1 );
   outputJack_1.SetWantsMouseNotifications( false );
   outputJack_1.SetPosition( 229, 313 );
   outputJack_1.SetSize( 25, 25 );
   outputJack_1.SetSkin( "Jack Round Plum Ring" );

   outputJack_3 = new VoltageAudioJack( "outputJack_2", "outputJack_2", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack_3 );
   outputJack_3.SetWantsMouseNotifications( false );
   outputJack_3.SetPosition( 283, 313 );
   outputJack_3.SetSize( 25, 25 );
   outputJack_3.SetSkin( "Jack Round Plum Ring" );

   outputJack_2 = new VoltageAudioJack( "outputJack", "outputJack", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack_2 );
   outputJack_2.SetWantsMouseNotifications( false );
   outputJack_2.SetPosition( 256, 313 );
   outputJack_2.SetSize( 25, 25 );
   outputJack_2.SetSkin( "Jack Round Plum Ring" );

   resXModJack = new VoltageAudioJack( "inputJack5", "inputJack5", this, JackType.JackType_AudioInput );
   AddComponent( resXModJack );
   resXModJack.SetWantsMouseNotifications( false );
   resXModJack.SetPosition( 41, 212 );
   resXModJack.SetSize( 25, 25 );
   resXModJack.SetSkin( "Jack Round Orange Ring" );

   shapeXModJack = new VoltageAudioJack( "inputJack8", "inputJack8", this, JackType.JackType_AudioInput );
   AddComponent( shapeXModJack );
   shapeXModJack.SetWantsMouseNotifications( false );
   shapeXModJack.SetPosition( 199, 238 );
   shapeXModJack.SetSize( 25, 25 );
   shapeXModJack.SetSkin( "Jack Round Orange Ring" );

   tuningDisplay = new VoltageLabel( "Tuning Display", "Tuning Display", this, "No Tuning" );
   AddComponent( tuningDisplay );
   tuningDisplay.SetWantsMouseNotifications( true );
   tuningDisplay.SetPosition( 72, 31 );
   tuningDisplay.SetSize( 172, 26 );
   tuningDisplay.SetEditable( false, false );
   tuningDisplay.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   tuningDisplay.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   tuningDisplay.SetColor( new Color( 255, 222, 139, 255 ) );
   tuningDisplay.SetBkColor( new Color( 237, 231, 231, 42 ) );
   tuningDisplay.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   tuningDisplay.SetBorderSize( 1 );
   tuningDisplay.SetMultiLineEdit( false );
   tuningDisplay.SetIsNumberEditor( false );
   tuningDisplay.SetNumberEditorRange( 0, 100 );
   tuningDisplay.SetNumberEditorInterval( 1 );
   tuningDisplay.SetNumberEditorUsesMouseWheel( false );
   tuningDisplay.SetHasCustomTextHoverColor( false );
   tuningDisplay.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   tuningDisplay.SetFont( "Arial Black", 14, false, false );

   oscType1Label = new VoltageLabel( "textLabel14", "textLabel14", this, "BP" );
   AddComponent( oscType1Label );
   oscType1Label.SetWantsMouseNotifications( true );
   oscType1Label.SetPosition( 139, 193 );
   oscType1Label.SetSize( 40, 16 );
   oscType1Label.SetEditable( false, false );
   oscType1Label.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   oscType1Label.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   oscType1Label.SetColor( new Color( 255, 255, 139, 255 ) );
   oscType1Label.SetBkColor( new Color( 0, 0, 0, 42 ) );
   oscType1Label.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   oscType1Label.SetBorderSize( 1 );
   oscType1Label.SetMultiLineEdit( false );
   oscType1Label.SetIsNumberEditor( false );
   oscType1Label.SetNumberEditorRange( 0, 100 );
   oscType1Label.SetNumberEditorInterval( 1 );
   oscType1Label.SetNumberEditorUsesMouseWheel( false );
   oscType1Label.SetHasCustomTextHoverColor( false );
   oscType1Label.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   oscType1Label.SetFont( "Arial Black", 14, false, false );

   shapeXKnob = new VoltageKnob( "knob16", "B X Balance", this, 0.0, 1.0, 0.5 );
   AddComponent( shapeXKnob );
   shapeXKnob.SetWantsMouseNotifications( false );
   shapeXKnob.SetPosition( 194, 145 );
   shapeXKnob.SetSize( 34, 34 );
   shapeXKnob.SetSkin( "Knurled Plastic White-Black Top" );
   shapeXKnob.SetRange( 0.0, 1.0, 0.5, false, 0 );
   shapeXKnob.SetKnobParams( 215, 145 );
   shapeXKnob.DisplayValueInPercent( true );
   shapeXKnob.SetKnobAdjustsRing( true );

   resoXKnob = new VoltageKnob( "knob14", "A X Balance", this, 0.0, 1.0, 0.5 );
   AddComponent( resoXKnob );
   resoXKnob.SetWantsMouseNotifications( false );
   resoXKnob.SetPosition( 36, 119 );
   resoXKnob.SetSize( 34, 34 );
   resoXKnob.SetSkin( "Knurled Plastic White-Black Top" );
   resoXKnob.SetRange( 0.0, 1.0, 0.5, false, 0 );
   resoXKnob.SetKnobParams( 215, 145 );
   resoXKnob.DisplayValueInPercent( true );
   resoXKnob.SetKnobAdjustsRing( true );

   glideUp = new VoltageKnob( "knob18", "Scene Change Portamento Ascending", this, 0.75, 1.0, 0.75 );
   AddComponent( glideUp );
   glideUp.SetWantsMouseNotifications( false );
   glideUp.SetPosition( 76, 70 );
   glideUp.SetSize( 26, 26 );
   glideUp.SetSkin( "Plastic Yellow" );
   glideUp.SetRange( 0.75, 1.0, 0.75, false, 0 );
   glideUp.SetKnobParams( 215, 145 );
   glideUp.DisplayValueInPercent( true );
   glideUp.SetKnobAdjustsRing( true );

   glideDown = new VoltageKnob( "knob19", "Scene Change Portamento Descending", this, 0.75, 1.0, 0.75 );
   AddComponent( glideDown );
   glideDown.SetWantsMouseNotifications( false );
   glideDown.SetPosition( 214, 70 );
   glideDown.SetSize( 26, 26 );
   glideDown.SetSkin( "Plastic Yellow" );
   glideDown.SetRange( 0.75, 1.0, 0.75, false, 0 );
   glideDown.SetKnobParams( 215, 145 );
   glideDown.DisplayValueInPercent( true );
   glideDown.SetKnobAdjustsRing( true );

   textLabel16 = new VoltageLabel( "textLabel16", "textLabel16", this, "Equilibrium Pyramid III" );
   AddComponent( textLabel16 );
   textLabel16.SetWantsMouseNotifications( false );
   textLabel16.SetPosition( 92, 0 );
   textLabel16.SetSize( 132, 27 );
   textLabel16.SetEditable( false, false );
   textLabel16.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel16.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel16.SetColor( new Color( 255, 162, 0, 255 ) );
   textLabel16.SetBkColor( new Color( 0, 0, 0, 26 ) );
   textLabel16.SetBorderColor( new Color( 255, 255, 255, 33 ) );
   textLabel16.SetBorderSize( 2 );
   textLabel16.SetMultiLineEdit( false );
   textLabel16.SetIsNumberEditor( false );
   textLabel16.SetNumberEditorRange( 0, 100 );
   textLabel16.SetNumberEditorInterval( 1 );
   textLabel16.SetNumberEditorUsesMouseWheel( false );
   textLabel16.SetHasCustomTextHoverColor( false );
   textLabel16.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel16.SetFont( "Georgia", 16, false, true );

   textLabel17 = new VoltageLabel( "textLabel17", "textLabel17", this, "CV In" );
   AddComponent( textLabel17 );
   textLabel17.SetWantsMouseNotifications( false );
   textLabel17.SetPosition( 0, 338 );
   textLabel17.SetSize( 40, 14 );
   textLabel17.SetEditable( false, false );
   textLabel17.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel17.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel17.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel17.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel17.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel17.SetBorderSize( 1 );
   textLabel17.SetMultiLineEdit( false );
   textLabel17.SetIsNumberEditor( false );
   textLabel17.SetNumberEditorRange( 0, 100 );
   textLabel17.SetNumberEditorInterval( 1 );
   textLabel17.SetNumberEditorUsesMouseWheel( false );
   textLabel17.SetHasCustomTextHoverColor( false );
   textLabel17.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel17.SetFont( "<Sans-Serif>", 12, false, false );

   textLabel21 = new VoltageLabel( "textLabel28", "textLabel28", this, "3" );
   AddComponent( textLabel21 );
   textLabel21.SetWantsMouseNotifications( false );
   textLabel21.SetPosition( 287, 338 );
   textLabel21.SetSize( 17, 14 );
   textLabel21.SetEditable( false, false );
   textLabel21.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel21.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel21.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel21.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel21.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel21.SetBorderSize( 1 );
   textLabel21.SetMultiLineEdit( false );
   textLabel21.SetIsNumberEditor( false );
   textLabel21.SetNumberEditorRange( 0, 100 );
   textLabel21.SetNumberEditorInterval( 1 );
   textLabel21.SetNumberEditorUsesMouseWheel( false );
   textLabel21.SetHasCustomTextHoverColor( false );
   textLabel21.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel21.SetFont( "<Sans-Serif>", 12, false, false );

   textLabel20 = new VoltageLabel( "textLabel27", "textLabel27", this, "1" );
   AddComponent( textLabel20 );
   textLabel20.SetWantsMouseNotifications( false );
   textLabel20.SetPosition( 233, 338 );
   textLabel20.SetSize( 17, 14 );
   textLabel20.SetEditable( false, false );
   textLabel20.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel20.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel20.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel20.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel20.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel20.SetBorderSize( 1 );
   textLabel20.SetMultiLineEdit( false );
   textLabel20.SetIsNumberEditor( false );
   textLabel20.SetNumberEditorRange( 0, 100 );
   textLabel20.SetNumberEditorInterval( 1 );
   textLabel20.SetNumberEditorUsesMouseWheel( false );
   textLabel20.SetHasCustomTextHoverColor( false );
   textLabel20.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel20.SetFont( "<Sans-Serif>", 12, false, false );

   textLabel18 = new VoltageLabel( "textLabel18", "textLabel18", this, "2" );
   AddComponent( textLabel18 );
   textLabel18.SetWantsMouseNotifications( false );
   textLabel18.SetPosition( 260, 338 );
   textLabel18.SetSize( 17, 14 );
   textLabel18.SetEditable( false, false );
   textLabel18.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel18.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel18.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel18.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel18.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel18.SetBorderSize( 1 );
   textLabel18.SetMultiLineEdit( false );
   textLabel18.SetIsNumberEditor( false );
   textLabel18.SetNumberEditorRange( 0, 100 );
   textLabel18.SetNumberEditorInterval( 1 );
   textLabel18.SetNumberEditorUsesMouseWheel( false );
   textLabel18.SetHasCustomTextHoverColor( false );
   textLabel18.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel18.SetFont( "<Sans-Serif>", 12, false, false );

   fmInput = new VoltageAudioJack( "inputJack7", "inputJack7", this, JackType.JackType_AudioInput );
   AddComponent( fmInput );
   fmInput.SetWantsMouseNotifications( false );
   fmInput.SetPosition( 77, 313 );
   fmInput.SetSize( 25, 25 );
   fmInput.SetSkin( "Jack Round Orange Ring" );

   fmModAmt = new VoltageKnob( "knob20", "FM Mod Amt", this, 0.0, 1.0, 0.0 );
   AddComponent( fmModAmt );
   fmModAmt.SetWantsMouseNotifications( false );
   fmModAmt.SetPosition( 45, 312 );
   fmModAmt.SetSize( 27, 27 );
   fmModAmt.SetSkin( "Plastic Cream" );
   fmModAmt.SetRange( 0.0, 1.0, 0.0, false, 0 );
   fmModAmt.SetKnobParams( 215, 145 );
   fmModAmt.DisplayValueInPercent( false );
   fmModAmt.SetKnobAdjustsRing( true );

   filterMode1Button = new VoltageButton( "button38", "button38", this );
   AddComponent( filterMode1Button );
   filterMode1Button.SetWantsMouseNotifications( true );
   filterMode1Button.SetPosition( 144, 162 );
   filterMode1Button.SetSize( 28, 28 );
   filterMode1Button.SetSkin( "2500 Square Big On-On" );
   filterMode1Button.ShowOverlay( true );
   filterMode1Button.SetOverlayText( "1" );
   filterMode1Button.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   filterMode1Button.SetOverlayTextColor( new Color( 0, 0, 0 ) );
   filterMode1Button.SetOverlayArea( 0, 0, 0, 0 );
   filterMode1Button.SetOverlayTextJustification( VoltageButton.Justification.Centered );
   filterMode1Button.SetAutoRepeat( false );

   filterMode2Button = new VoltageButton( "button39", "button39", this );
   AddComponent( filterMode2Button );
   filterMode2Button.SetWantsMouseNotifications( true );
   filterMode2Button.SetPosition( 13, 53 );
   filterMode2Button.SetSize( 28, 28 );
   filterMode2Button.SetSkin( "2500 Square Big On-On" );
   filterMode2Button.ShowOverlay( true );
   filterMode2Button.SetOverlayText( "2" );
   filterMode2Button.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   filterMode2Button.SetOverlayTextColor( new Color( 0, 0, 0 ) );
   filterMode2Button.SetOverlayArea( 0, 0, 0, 0 );
   filterMode2Button.SetOverlayTextJustification( VoltageButton.Justification.Centered );
   filterMode2Button.SetAutoRepeat( false );

   filterMode3Button = new VoltageButton( "button40", "button40", this );
   AddComponent( filterMode3Button );
   filterMode3Button.SetWantsMouseNotifications( true );
   filterMode3Button.SetPosition( 275, 53 );
   filterMode3Button.SetSize( 28, 28 );
   filterMode3Button.SetSkin( "2500 Square Big On-On" );
   filterMode3Button.ShowOverlay( true );
   filterMode3Button.SetOverlayText( "3" );
   filterMode3Button.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   filterMode3Button.SetOverlayTextColor( new Color( 0, 0, 0 ) );
   filterMode3Button.SetOverlayArea( 0, 0, 0, 0 );
   filterMode3Button.SetOverlayTextJustification( VoltageButton.Justification.Centered );
   filterMode3Button.SetAutoRepeat( false );

   modModeLabelB_3 = new VoltageLabel( "textLabel21", "textLabel21", this, "Glide Up" );
   AddComponent( modModeLabelB_3 );
   modModeLabelB_3.SetWantsMouseNotifications( false );
   modModeLabelB_3.SetPosition( 72, 98 );
   modModeLabelB_3.SetSize( 36, 24 );
   modModeLabelB_3.SetEditable( false, false );
   modModeLabelB_3.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modModeLabelB_3.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modModeLabelB_3.SetColor( new Color( 255, 255, 255, 255 ) );
   modModeLabelB_3.SetBkColor( new Color( 0, 0, 0, 42 ) );
   modModeLabelB_3.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modModeLabelB_3.SetBorderSize( 1 );
   modModeLabelB_3.SetMultiLineEdit( true );
   modModeLabelB_3.SetIsNumberEditor( false );
   modModeLabelB_3.SetNumberEditorRange( 0, 100 );
   modModeLabelB_3.SetNumberEditorInterval( 1 );
   modModeLabelB_3.SetNumberEditorUsesMouseWheel( false );
   modModeLabelB_3.SetHasCustomTextHoverColor( false );
   modModeLabelB_3.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modModeLabelB_3.SetFont( "Arial", 12, false, false );

   modModeLabelB_4 = new VoltageLabel( "textLabel22", "textLabel22", this, "Glide Down" );
   AddComponent( modModeLabelB_4 );
   modModeLabelB_4.SetWantsMouseNotifications( false );
   modModeLabelB_4.SetPosition( 210, 98 );
   modModeLabelB_4.SetSize( 36, 24 );
   modModeLabelB_4.SetEditable( false, false );
   modModeLabelB_4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modModeLabelB_4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modModeLabelB_4.SetColor( new Color( 255, 255, 255, 255 ) );
   modModeLabelB_4.SetBkColor( new Color( 0, 0, 0, 42 ) );
   modModeLabelB_4.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modModeLabelB_4.SetBorderSize( 1 );
   modModeLabelB_4.SetMultiLineEdit( true );
   modModeLabelB_4.SetIsNumberEditor( false );
   modModeLabelB_4.SetNumberEditorRange( 0, 100 );
   modModeLabelB_4.SetNumberEditorInterval( 1 );
   modModeLabelB_4.SetNumberEditorUsesMouseWheel( false );
   modModeLabelB_4.SetHasCustomTextHoverColor( false );
   modModeLabelB_4.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modModeLabelB_4.SetFont( "Arial", 12, false, false );

   oscType2Label = new VoltageLabel( "textLabel15", "textLabel15", this, "BP" );
   AddComponent( oscType2Label );
   oscType2Label.SetWantsMouseNotifications( true );
   oscType2Label.SetPosition( 7, 84 );
   oscType2Label.SetSize( 40, 16 );
   oscType2Label.SetEditable( false, false );
   oscType2Label.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   oscType2Label.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   oscType2Label.SetColor( new Color( 255, 255, 139, 255 ) );
   oscType2Label.SetBkColor( new Color( 0, 0, 0, 42 ) );
   oscType2Label.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   oscType2Label.SetBorderSize( 1 );
   oscType2Label.SetMultiLineEdit( false );
   oscType2Label.SetIsNumberEditor( false );
   oscType2Label.SetNumberEditorRange( 0, 100 );
   oscType2Label.SetNumberEditorInterval( 1 );
   oscType2Label.SetNumberEditorUsesMouseWheel( false );
   oscType2Label.SetHasCustomTextHoverColor( false );
   oscType2Label.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   oscType2Label.SetFont( "Arial Black", 14, false, false );

   modModeLabelB_5 = new VoltageLabel( "textLabel23", "textLabel23", this, "A X" );
   AddComponent( modModeLabelB_5 );
   modModeLabelB_5.SetWantsMouseNotifications( false );
   modModeLabelB_5.SetPosition( 38, 155 );
   modModeLabelB_5.SetSize( 30, 16 );
   modModeLabelB_5.SetEditable( false, false );
   modModeLabelB_5.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modModeLabelB_5.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modModeLabelB_5.SetColor( new Color( 255, 255, 255, 255 ) );
   modModeLabelB_5.SetBkColor( new Color( 0, 0, 0, 42 ) );
   modModeLabelB_5.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modModeLabelB_5.SetBorderSize( 1 );
   modModeLabelB_5.SetMultiLineEdit( false );
   modModeLabelB_5.SetIsNumberEditor( false );
   modModeLabelB_5.SetNumberEditorRange( 0, 100 );
   modModeLabelB_5.SetNumberEditorInterval( 1 );
   modModeLabelB_5.SetNumberEditorUsesMouseWheel( false );
   modModeLabelB_5.SetHasCustomTextHoverColor( false );
   modModeLabelB_5.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modModeLabelB_5.SetFont( "Arial", 12, false, false );

   modModeLabelB_6 = new VoltageLabel( "textLabel24", "textLabel24", this, "A Y" );
   AddComponent( modModeLabelB_6 );
   modModeLabelB_6.SetWantsMouseNotifications( false );
   modModeLabelB_6.SetPosition( 90, 181 );
   modModeLabelB_6.SetSize( 30, 16 );
   modModeLabelB_6.SetEditable( false, false );
   modModeLabelB_6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modModeLabelB_6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modModeLabelB_6.SetColor( new Color( 255, 255, 255, 255 ) );
   modModeLabelB_6.SetBkColor( new Color( 0, 0, 0, 42 ) );
   modModeLabelB_6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modModeLabelB_6.SetBorderSize( 1 );
   modModeLabelB_6.SetMultiLineEdit( false );
   modModeLabelB_6.SetIsNumberEditor( false );
   modModeLabelB_6.SetNumberEditorRange( 0, 100 );
   modModeLabelB_6.SetNumberEditorInterval( 1 );
   modModeLabelB_6.SetNumberEditorUsesMouseWheel( false );
   modModeLabelB_6.SetHasCustomTextHoverColor( false );
   modModeLabelB_6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modModeLabelB_6.SetFont( "Arial", 12, false, false );

   modModeLabelB_7 = new VoltageLabel( "textLabel25", "textLabel25", this, "B X" );
   AddComponent( modModeLabelB_7 );
   modModeLabelB_7.SetWantsMouseNotifications( false );
   modModeLabelB_7.SetPosition( 196, 181 );
   modModeLabelB_7.SetSize( 30, 16 );
   modModeLabelB_7.SetEditable( false, false );
   modModeLabelB_7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modModeLabelB_7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modModeLabelB_7.SetColor( new Color( 255, 255, 255, 255 ) );
   modModeLabelB_7.SetBkColor( new Color( 0, 0, 0, 42 ) );
   modModeLabelB_7.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modModeLabelB_7.SetBorderSize( 1 );
   modModeLabelB_7.SetMultiLineEdit( false );
   modModeLabelB_7.SetIsNumberEditor( false );
   modModeLabelB_7.SetNumberEditorRange( 0, 100 );
   modModeLabelB_7.SetNumberEditorInterval( 1 );
   modModeLabelB_7.SetNumberEditorUsesMouseWheel( false );
   modModeLabelB_7.SetHasCustomTextHoverColor( false );
   modModeLabelB_7.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modModeLabelB_7.SetFont( "Arial", 12, false, false );

   modModeLabelB_8 = new VoltageLabel( "textLabel26", "textLabel26", this, "B Y" );
   AddComponent( modModeLabelB_8 );
   modModeLabelB_8.SetWantsMouseNotifications( false );
   modModeLabelB_8.SetPosition( 248, 155 );
   modModeLabelB_8.SetSize( 30, 16 );
   modModeLabelB_8.SetEditable( false, false );
   modModeLabelB_8.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modModeLabelB_8.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modModeLabelB_8.SetColor( new Color( 255, 255, 255, 255 ) );
   modModeLabelB_8.SetBkColor( new Color( 0, 0, 0, 42 ) );
   modModeLabelB_8.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modModeLabelB_8.SetBorderSize( 1 );
   modModeLabelB_8.SetMultiLineEdit( false );
   modModeLabelB_8.SetIsNumberEditor( false );
   modModeLabelB_8.SetNumberEditorRange( 0, 100 );
   modModeLabelB_8.SetNumberEditorInterval( 1 );
   modModeLabelB_8.SetNumberEditorUsesMouseWheel( false );
   modModeLabelB_8.SetHasCustomTextHoverColor( false );
   modModeLabelB_8.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modModeLabelB_8.SetFont( "Arial", 12, false, false );

   oscType3Label = new VoltageLabel( "textLabel20", "textLabel20", this, "BP" );
   AddComponent( oscType3Label );
   oscType3Label.SetWantsMouseNotifications( true );
   oscType3Label.SetPosition( 270, 84 );
   oscType3Label.SetSize( 40, 16 );
   oscType3Label.SetEditable( false, false );
   oscType3Label.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   oscType3Label.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   oscType3Label.SetColor( new Color( 255, 255, 139, 255 ) );
   oscType3Label.SetBkColor( new Color( 0, 0, 0, 42 ) );
   oscType3Label.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   oscType3Label.SetBorderSize( 1 );
   oscType3Label.SetMultiLineEdit( false );
   oscType3Label.SetIsNumberEditor( false );
   oscType3Label.SetNumberEditorRange( 0, 100 );
   oscType3Label.SetNumberEditorInterval( 1 );
   oscType3Label.SetNumberEditorUsesMouseWheel( false );
   oscType3Label.SetHasCustomTextHoverColor( false );
   oscType3Label.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   oscType3Label.SetFont( "Arial Black", 14, false, false );

   shapeYKnob = new VoltageKnob( "knob17", "B Y Balance", this, 0.0, 1.0, 0.5 );
   AddComponent( shapeYKnob );
   shapeYKnob.SetWantsMouseNotifications( false );
   shapeYKnob.SetPosition( 246, 119 );
   shapeYKnob.SetSize( 34, 34 );
   shapeYKnob.SetSkin( "Knurled Plastic White-Black Top" );
   shapeYKnob.SetRange( 0.0, 1.0, 0.5, false, 0 );
   shapeYKnob.SetKnobParams( 215, 145 );
   shapeYKnob.DisplayValueInPercent( true );
   shapeYKnob.SetKnobAdjustsRing( true );

   resoYKnob = new VoltageKnob( "knob15", "A Y Balance", this, 0.0, 1.0, 0.5 );
   AddComponent( resoYKnob );
   resoYKnob.SetWantsMouseNotifications( false );
   resoYKnob.SetPosition( 88, 145 );
   resoYKnob.SetSize( 34, 34 );
   resoYKnob.SetSkin( "Knurled Plastic White-Black Top" );
   resoYKnob.SetRange( 0.0, 1.0, 0.5, false, 0 );
   resoYKnob.SetKnobParams( 215, 145 );
   resoYKnob.DisplayValueInPercent( true );
   resoYKnob.SetKnobAdjustsRing( true );

   resoYModAmt = new VoltageKnob( "knob7", "A Y Mod Amount", this, 0.0, 1.0, 0.5 );
   AddComponent( resoYModAmt );
   resoYModAmt.SetWantsMouseNotifications( false );
   resoYModAmt.SetPosition( 92, 203 );
   resoYModAmt.SetSize( 26, 26 );
   resoYModAmt.SetSkin( "Plastic Cream" );
   resoYModAmt.SetRange( 0.0, 1.0, 0.5, false, 0 );
   resoYModAmt.SetKnobParams( 215, 145 );
   resoYModAmt.DisplayValueInPercent( true );
   resoYModAmt.SetKnobAdjustsRing( true );

   resYModJack = new VoltageAudioJack( "inputJack6", "inputJack6", this, JackType.JackType_AudioInput );
   AddComponent( resYModJack );
   resYModJack.SetWantsMouseNotifications( false );
   resYModJack.SetPosition( 93, 238 );
   resYModJack.SetSize( 25, 25 );
   resYModJack.SetSkin( "Jack Round Orange Ring" );

   shapeYModJack = new VoltageAudioJack( "inputJack9", "inputJack9", this, JackType.JackType_AudioInput );
   AddComponent( shapeYModJack );
   shapeYModJack.SetWantsMouseNotifications( false );
   shapeYModJack.SetPosition( 251, 212 );
   shapeYModJack.SetSize( 25, 25 );
   shapeYModJack.SetSkin( "Jack Round Orange Ring" );

   menuLabel = new VoltageLabel( "MenuLabel", "Menu Label", this, "Menu" );
   AddComponent( menuLabel );
   menuLabel.SetWantsMouseNotifications( true );
   menuLabel.SetPosition( 127, 221 );
   menuLabel.SetSize( 63, 48 );
   menuLabel.SetEditable( false, false );
   menuLabel.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   menuLabel.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   menuLabel.SetColor( new Color( 79, 59, 77, 187 ) );
   menuLabel.SetBkColor( new Color( 243, 239, 244, 88 ) );
   menuLabel.SetBorderColor( new Color( 221, 208, 208, 196 ) );
   menuLabel.SetBorderSize( 2 );
   menuLabel.SetMultiLineEdit( false );
   menuLabel.SetIsNumberEditor( false );
   menuLabel.SetNumberEditorRange( 0, 100 );
   menuLabel.SetNumberEditorInterval( 1 );
   menuLabel.SetNumberEditorUsesMouseWheel( false );
   menuLabel.SetHasCustomTextHoverColor( false );
   menuLabel.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   menuLabel.SetFont( "Impact", 18, false, false );

   sceneButton1 = new VoltageToggle( "toggleButton1", "Scene Button 1", this, true, 1 );
   AddComponent( sceneButton1 );
   sceneButton1.SetWantsMouseNotifications( true );
   sceneButton1.SetPosition( 105, 280 );
   sceneButton1.SetSize( 21, 21 );
   sceneButton1.SetSkin( "Mini Amber" );
   sceneButton1.ShowOverlay( true );
   sceneButton1.SetOverlayText( "1" );
   sceneButton1.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton1.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton1.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton1.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton2 = new VoltageToggle( "toggleButton2", "Scene Button 2", this, true, 1 );
   AddComponent( sceneButton2 );
   sceneButton2.SetWantsMouseNotifications( true );
   sceneButton2.SetPosition( 128, 280 );
   sceneButton2.SetSize( 21, 21 );
   sceneButton2.SetSkin( "Mini Amber" );
   sceneButton2.ShowOverlay( true );
   sceneButton2.SetOverlayText( "2" );
   sceneButton2.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton2.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton2.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton2.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton3 = new VoltageToggle( "toggleButton3", "Scene Button 3", this, true, 1 );
   AddComponent( sceneButton3 );
   sceneButton3.SetWantsMouseNotifications( true );
   sceneButton3.SetPosition( 151, 280 );
   sceneButton3.SetSize( 21, 21 );
   sceneButton3.SetSkin( "Mini Amber" );
   sceneButton3.ShowOverlay( true );
   sceneButton3.SetOverlayText( "3" );
   sceneButton3.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton3.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton3.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton3.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton4 = new VoltageToggle( "toggleButton4", "Scene Button 4", this, true, 1 );
   AddComponent( sceneButton4 );
   sceneButton4.SetWantsMouseNotifications( true );
   sceneButton4.SetPosition( 174, 280 );
   sceneButton4.SetSize( 21, 21 );
   sceneButton4.SetSkin( "Mini Amber" );
   sceneButton4.ShowOverlay( true );
   sceneButton4.SetOverlayText( "4" );
   sceneButton4.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton4.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton4.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton4.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton5 = new VoltageToggle( "toggleButton5", "Scene Button 5", this, true, 1 );
   AddComponent( sceneButton5 );
   sceneButton5.SetWantsMouseNotifications( true );
   sceneButton5.SetPosition( 197, 280 );
   sceneButton5.SetSize( 21, 21 );
   sceneButton5.SetSkin( "Mini Amber" );
   sceneButton5.ShowOverlay( true );
   sceneButton5.SetOverlayText( "5" );
   sceneButton5.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton5.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton5.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton5.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton6 = new VoltageToggle( "toggleButton6", "Scene Button 6", this, true, 1 );
   AddComponent( sceneButton6 );
   sceneButton6.SetWantsMouseNotifications( true );
   sceneButton6.SetPosition( 220, 280 );
   sceneButton6.SetSize( 21, 21 );
   sceneButton6.SetSkin( "Mini Amber" );
   sceneButton6.ShowOverlay( true );
   sceneButton6.SetOverlayText( "6" );
   sceneButton6.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton6.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton6.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton6.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton7 = new VoltageToggle( "toggleButton7", "Scene Button 7", this, true, 1 );
   AddComponent( sceneButton7 );
   sceneButton7.SetWantsMouseNotifications( true );
   sceneButton7.SetPosition( 243, 280 );
   sceneButton7.SetSize( 21, 21 );
   sceneButton7.SetSkin( "Mini Amber" );
   sceneButton7.ShowOverlay( true );
   sceneButton7.SetOverlayText( "7" );
   sceneButton7.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton7.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton7.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton7.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton8 = new VoltageToggle( "toggleButton8", "Scene Button 8", this, true, 1 );
   AddComponent( sceneButton8 );
   sceneButton8.SetWantsMouseNotifications( true );
   sceneButton8.SetPosition( 266, 280 );
   sceneButton8.SetSize( 21, 21 );
   sceneButton8.SetSkin( "Mini Amber" );
   sceneButton8.ShowOverlay( true );
   sceneButton8.SetOverlayText( "8" );
   sceneButton8.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton8.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton8.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton8.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   textLabel6 = new VoltageLabel( "textLabel6", "textLabel6", this, "16'" );
   AddComponent( textLabel6 );
   textLabel6.SetWantsMouseNotifications( false );
   textLabel6.SetPosition( 132, 339 );
   textLabel6.SetSize( 21, 15 );
   textLabel6.SetEditable( false, false );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel6.SetColor( new Color( 8, 63, 86, 255 ) );
   textLabel6.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel6.SetBorderSize( 1 );
   textLabel6.SetMultiLineEdit( false );
   textLabel6.SetIsNumberEditor( false );
   textLabel6.SetNumberEditorRange( 0, 100 );
   textLabel6.SetNumberEditorInterval( 1 );
   textLabel6.SetNumberEditorUsesMouseWheel( false );
   textLabel6.SetHasCustomTextHoverColor( false );
   textLabel6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel6.SetFont( "Times New Roman", 12, false, false );

   textLabel8 = new VoltageLabel( "textLabel8", "textLabel8", this, "8'" );
   AddComponent( textLabel8 );
   textLabel8.SetWantsMouseNotifications( false );
   textLabel8.SetPosition( 155, 339 );
   textLabel8.SetSize( 21, 15 );
   textLabel8.SetEditable( false, false );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel8.SetColor( new Color( 8, 63, 86, 255 ) );
   textLabel8.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel8.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel8.SetBorderSize( 1 );
   textLabel8.SetMultiLineEdit( false );
   textLabel8.SetIsNumberEditor( false );
   textLabel8.SetNumberEditorRange( 0, 100 );
   textLabel8.SetNumberEditorInterval( 1 );
   textLabel8.SetNumberEditorUsesMouseWheel( false );
   textLabel8.SetHasCustomTextHoverColor( false );
   textLabel8.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel8.SetFont( "Times New Roman", 12, false, false );

   textLabel11 = new VoltageLabel( "textLabel11", "textLabel11", this, "4'" );
   AddComponent( textLabel11 );
   textLabel11.SetWantsMouseNotifications( false );
   textLabel11.SetPosition( 178, 339 );
   textLabel11.SetSize( 21, 15 );
   textLabel11.SetEditable( false, false );
   textLabel11.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel11.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel11.SetColor( new Color( 8, 63, 86, 255 ) );
   textLabel11.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel11.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel11.SetBorderSize( 1 );
   textLabel11.SetMultiLineEdit( false );
   textLabel11.SetIsNumberEditor( false );
   textLabel11.SetNumberEditorRange( 0, 100 );
   textLabel11.SetNumberEditorInterval( 1 );
   textLabel11.SetNumberEditorUsesMouseWheel( false );
   textLabel11.SetHasCustomTextHoverColor( false );
   textLabel11.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel11.SetFont( "Times New Roman", 12, false, false );

   textLabel12 = new VoltageLabel( "textLabel12", "textLabel12", this, "2'" );
   AddComponent( textLabel12 );
   textLabel12.SetWantsMouseNotifications( false );
   textLabel12.SetPosition( 201, 339 );
   textLabel12.SetSize( 21, 15 );
   textLabel12.SetEditable( false, false );
   textLabel12.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel12.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel12.SetColor( new Color( 8, 63, 86, 255 ) );
   textLabel12.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabel12.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel12.SetBorderSize( 1 );
   textLabel12.SetMultiLineEdit( false );
   textLabel12.SetIsNumberEditor( false );
   textLabel12.SetNumberEditorRange( 0, 100 );
   textLabel12.SetNumberEditorInterval( 1 );
   textLabel12.SetNumberEditorUsesMouseWheel( false );
   textLabel12.SetHasCustomTextHoverColor( false );
   textLabel12.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel12.SetFont( "Times New Roman", 12, false, false );

   button16Foot = new VoltageButton( "button1", "button1", this );
   AddComponent( button16Foot );
   button16Foot.SetWantsMouseNotifications( false );
   button16Foot.SetPosition( 132, 325 );
   button16Foot.SetSize( 21, 15 );
   button16Foot.SetSkin( "White Organ-Style" );
   button16Foot.ShowOverlay( false );
   button16Foot.SetOverlayText( "" );
   button16Foot.SetAutoRepeat( false );

   button8Foot = new VoltageButton( "button2", "button2", this );
   AddComponent( button8Foot );
   button8Foot.SetWantsMouseNotifications( false );
   button8Foot.SetPosition( 155, 325 );
   button8Foot.SetSize( 21, 15 );
   button8Foot.SetSkin( "White Organ-Style" );
   button8Foot.ShowOverlay( false );
   button8Foot.SetOverlayText( "" );
   button8Foot.SetAutoRepeat( false );

   button4Foot = new VoltageButton( "button3", "button3", this );
   AddComponent( button4Foot );
   button4Foot.SetWantsMouseNotifications( false );
   button4Foot.SetPosition( 178, 325 );
   button4Foot.SetSize( 21, 15 );
   button4Foot.SetSkin( "White Organ-Style" );
   button4Foot.ShowOverlay( false );
   button4Foot.SetOverlayText( "" );
   button4Foot.SetAutoRepeat( false );

   button2Foot = new VoltageButton( "button4", "button4", this );
   AddComponent( button2Foot );
   button2Foot.SetWantsMouseNotifications( false );
   button2Foot.SetPosition( 201, 325 );
   button2Foot.SetSize( 21, 15 );
   button2Foot.SetSkin( "White Organ-Style" );
   button2Foot.ShowOverlay( false );
   button2Foot.SetOverlayText( "" );
   button2Foot.SetAutoRepeat( false );

   button32Foot = new VoltageButton( "button5", "button5", this );
   AddComponent( button32Foot );
   button32Foot.SetWantsMouseNotifications( true );
   button32Foot.SetPosition( 109, 325 );
   button32Foot.SetSize( 21, 15 );
   button32Foot.SetSkin( "White Organ-Style" );
   button32Foot.ShowOverlay( false );
   button32Foot.SetOverlayText( "" );
   button32Foot.SetAutoRepeat( false );
}

void InitializeControls2()
{

   text32Foot = new VoltageLabel( "textLabel13", "textLabel13", this, "32'" );
   AddComponent( text32Foot );
   text32Foot.SetWantsMouseNotifications( false );
   text32Foot.SetPosition( 109, 339 );
   text32Foot.SetSize( 21, 15 );
   text32Foot.SetEditable( false, false );
   text32Foot.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   text32Foot.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   text32Foot.SetColor( new Color( 8, 63, 86, 255 ) );
   text32Foot.SetBkColor( new Color( 65, 65, 65, 0 ) );
   text32Foot.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   text32Foot.SetBorderSize( 1 );
   text32Foot.SetMultiLineEdit( false );
   text32Foot.SetIsNumberEditor( false );
   text32Foot.SetNumberEditorRange( 0, 100 );
   text32Foot.SetNumberEditorInterval( 1 );
   text32Foot.SetNumberEditorUsesMouseWheel( false );
   text32Foot.SetHasCustomTextHoverColor( false );
   text32Foot.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   text32Foot.SetFont( "Times New Roman", 12, false, false );

   LED_32 = new VoltageLED( "LED1", "LED1", this );
   AddComponent( LED_32 );
   LED_32.SetWantsMouseNotifications( false );
   LED_32.SetPosition( 114, 315 );
   LED_32.SetSize( 11, 11 );
   LED_32.SetSkin( "Red" );

   LED_16 = new VoltageLED( "LED2", "LED2", this );
   AddComponent( LED_16 );
   LED_16.SetWantsMouseNotifications( false );
   LED_16.SetPosition( 137, 315 );
   LED_16.SetSize( 11, 11 );
   LED_16.SetSkin( "Red" );

   LED_8 = new VoltageLED( "LED3", "LED3", this );
   AddComponent( LED_8 );
   LED_8.SetWantsMouseNotifications( false );
   LED_8.SetPosition( 160, 315 );
   LED_8.SetSize( 11, 11 );
   LED_8.SetSkin( "Red" );

   LED_4 = new VoltageLED( "LED4", "LED4", this );
   AddComponent( LED_4 );
   LED_4.SetWantsMouseNotifications( false );
   LED_4.SetPosition( 183, 315 );
   LED_4.SetSize( 11, 11 );
   LED_4.SetSkin( "Red" );

   LED_2 = new VoltageLED( "LED5", "LED5", this );
   AddComponent( LED_2 );
   LED_2.SetWantsMouseNotifications( false );
   LED_2.SetPosition( 206, 315 );
   LED_2.SetSize( 11, 11 );
   LED_2.SetSkin( "Red" );

   slider1 = new VoltageSlider( "slider1", "Even Distribution A", this, true, 0.0, 1.0, 0.5, 0 );
   AddComponent( slider1 );
   slider1.SetWantsMouseNotifications( false );
   slider1.SetPosition( 12, 118 );
   slider1.SetSize( 13, 130 );
   slider1.SetSkin( "Juno Ext Yellow" );
   slider1.DisplayValueInPercent( false );

   slider2 = new VoltageSlider( "slider2", "Even Distribution B", this, true, 0.0, 1.0, 0.5, 0 );
   AddComponent( slider2 );
   slider2.SetWantsMouseNotifications( false );
   slider2.SetPosition( 291, 118 );
   slider2.SetSize( 13, 130 );
   slider2.SetSkin( "Juno Ext Yellow" );
   slider2.DisplayValueInPercent( false );

   modeButtonPlus = new VoltageButton( "ModeButtonPlus_1", "Mode Button Plus", this );
   AddComponent( modeButtonPlus );
   modeButtonPlus.SetWantsMouseNotifications( true );
   modeButtonPlus.SetPosition( 225, 36 );
   modeButtonPlus.SetSize( 15, 15 );
   modeButtonPlus.SetSkin( "Up Button" );
   modeButtonPlus.ShowOverlay( false );
   modeButtonPlus.SetOverlayText( "" );
   modeButtonPlus.SetAutoRepeat( false );

   modeButtonMinus = new VoltageButton( "ModeButtonMinus", "Mode Button Minus", this );
   AddComponent( modeButtonMinus );
   modeButtonMinus.SetWantsMouseNotifications( true );
   modeButtonMinus.SetPosition( 76, 36 );
   modeButtonMinus.SetSize( 15, 15 );
   modeButtonMinus.SetSkin( "Down Button" );
   modeButtonMinus.ShowOverlay( false );
   modeButtonMinus.SetOverlayText( "" );
   modeButtonMinus.SetAutoRepeat( false );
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

   outputBuffer1 = new RingBufferFloat((short) 8);
   outputBuffer2 = new RingBufferFloat((short) 8);
   outputBuffer3 = new RingBufferFloat((short) 8);
   
   ellipse0.SetZOrder(100);
   ellipse1.SetZOrder(90);

   init();
   
   sceneIndex = 0;
   
   printOscTypes();
   lightLEDS();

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
         if (component == fmModAmt)
         {
            fmModAmountValue = (float) (doubleValue * doubleValue * doubleValue);
         }
         else if (component == glideUp)
         {
            double d = 1 - doubleValue * 0.97f;
            glideUpValue = 0.5f * (float) (d * d * d);
         }
         else if (component == glideDown)
         {
            double d = 1 - doubleValue * 0.97f;
            glideDownValue = 0.5f * (float) (d * d * d);
         }
         else if (component == Interval1Knob)
         {
            retuneOneScene(sceneIndex, 0, doubleValue);
         }
         else if (component == Interval2Knob)
         {
            retuneOneScene(sceneIndex, 1, doubleValue);
         }
         else if (component == Interval3Knob)
         {
            retuneOneScene(sceneIndex, 2, doubleValue);
         }
         else if (component == resoXKnob)
         {
            resoXVal = (float) doubleValue;
         }
         else if (component == resoYKnob)
         {
            resoYVal = (float) doubleValue;
         }
         else if (component == shapeXKnob)
         {
            shapeXVal = (float) doubleValue;
         }
         else if (component == shapeYKnob)
         {
            shapeYVal = (float) doubleValue;
         }
      }
      break;
   
      case Slider_Changed:   // doubleValue is the new slider value
      {
         if (component == slider1)
         {
            resoDistrib = (float) doubleValue;
         }
         else if (component == slider2)
         {
            shapeDistrib = (float) doubleValue;
         }
      }
      break;
   
      case Button_Changed:   // doubleValue is the new button/toggle button value
      {
         adjustSceneSelection();     
      
         old_foot_state = foot_state;
         if (component == button32Foot)
         {
            if (foot_state != 0)
            {
               foot_state = 0; 
               CreateUndoNode("changeFootState", "Change Transposition", old_foot_state, foot_state);
               setVOctBase();
               lightLEDS();
            }
         }
         else if (component == button16Foot)
         {
            if (foot_state != 1)
            {
               foot_state = 1; 
               CreateUndoNode("changeFootState", "Change Transposition", old_foot_state, foot_state);
               setVOctBase();
               lightLEDS();
            }
         }         
         else if (component == button8Foot)
         {
            if (foot_state != 2)
            {
               foot_state = 2; 
               CreateUndoNode("changeFootState", "Change Transposition", old_foot_state, foot_state);
               setVOctBase();
               lightLEDS();
            }
         }
         else if (component == button4Foot)
         {
            if (foot_state != 3)
            {
               foot_state = 3; 
               CreateUndoNode("changeFootState", "Change Transposition", old_foot_state, foot_state);
               setVOctBase();
               lightLEDS();
            }
         }
         else if (component == button2Foot)
         {
            if (foot_state != 4)
            {
               foot_state = 4; 
               CreateUndoNode("changeFootState", "Change Transposition", old_foot_state, foot_state);
               setVOctBase();
               lightLEDS();
            }
         }
         else if (component == filterMode1Button)
         {
            if (doubleValue > 0.0f)
            {
               int newVal = oscType1 + 1;
               if (newVal >= NUM_OSC_TYPES)
               {
                  newVal = 0;
               }
               
               if (oscType1 != newVal)
               {
                  CreateUndoNode("changeWaveType1", "Change Osc Type 1", oscType1, newVal);
                  oscType1 = newVal;
                  printOscTypes();
               }
            }
         }
         else if (component == filterMode2Button)
         {
            if (doubleValue > 0.0f)
            {
               int newVal = oscType2 + 1;
               if (newVal >= NUM_OSC_TYPES)
               {
                  newVal = 0;
               }
               
               if (oscType2 != newVal)
               {
                  CreateUndoNode("changeWaveType2", "Change Osc Type 2", oscType2, newVal);
                  oscType2 = newVal;
                  printOscTypes();
               }
            }
         }
         else if (component == filterMode3Button)
         {
            if (doubleValue > 0.0f)
            {
               int newVal = oscType3 + 1;
               if (newVal >= NUM_OSC_TYPES)
               {
                  newVal = 0;
               }
               
               if (oscType3 != newVal)
               {
                  CreateUndoNode("changeWaveType3", "Change Osc Type 3", oscType3, newVal);
                  oscType3 = newVal;
                  printOscTypes();
               }
            }
         }
         else if (component == modeButtonMinus)
         {
            if (doubleValue > 0.0f)
            {
               short newVal = (short) (MeineAkkorde.getTuningType() - 1);
               if (newVal < 0)
               {
                  newVal = (short) (MeineAkkorde.getNumTunings() - 1);
               }
               
               if (MeineAkkorde.getTuningType() != newVal)
               {
                  MeineAkkorde.setTuningType(newVal);
                  printTuningType();
               }
            }
         }
         else if (component == modeButtonPlus)
         {
            if (doubleValue > 0.0f)
            {
               short newVal = (short) (MeineAkkorde.getTuningType() + 1);
               if (newVal >= MeineAkkorde.getNumTunings())
               {
                  newVal = 0;
               }
               
               if (MeineAkkorde.getTuningType() != newVal)
               {
                  MeineAkkorde.setTuningType(newVal);
                  printTuningType();
               }
            }
         }
      }
      break;
   
      case Switch_Changed:   // doubleValue is the new switch value
      {
      }
      break;
   
      case Jack_Connected:   // longValue is the new cable ID
      {
         if (component == sceneSelectJack)
         {
            MySelector.activateScreenMarkers();
            adjustSceneSelection();
         }
         else if (component == pitchInput)
         {
            profVal1 = profVal2 = profVal3 = profVal4 = 0;
         }
      }
      break;
   
      case Jack_Disconnected:   // All cables have been disconnected from this jack
      {
         if (component == sceneSelectJack)
         {
            MySelector.deactivateScreenMarkers();
            adjustSceneSelection();
         }
         else if (component == pitchInput)
         {
            profVal1 = profVal2 = profVal3 = profVal4 = 0;
         }
      }
      break;
   
      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {
         if (!MySelector.areMarkersActive() && MySelector.areMarkersVisible())
         {    
            MySelector.turnAllSceneMarkersOff();
         }
         else if (MySelector.areMarkersActive())
         {
            MySelector.lightSceneMarkers();
         }
       
         adjustSceneSelection();
         
         timerCounter++;
         
         if (timerCounter % 2 == 0)
         {
            displayedResoXVal  = displayedResoXVal  * 0.8f + finalResoXVal  * 0.2f;
            displayedResoYVal  = displayedResoYVal  * 0.8f + (1 - finalResoYVal)  * 0.2f;
            displayedShapeXVal = displayedShapeXVal * 0.8f + finalShapeXVal * 0.2f;
            displayedShapeYVal = displayedShapeYVal * 0.8f + (1 - finalShapeYVal) * 0.2f;
         
            int xPos0 = 138 + (int) ((40 - 14) * displayedResoXVal);
            int yPos0 = 63  + (int) ((40 - 14) * displayedResoYVal); 
            int xPos1 = 138 + (int) ((40 - 14) * displayedShapeXVal); 
            int yPos1 = 63  + (int) ((40 - 14) * displayedShapeYVal);
            
            ellipse0.SetPosition(xPos0, yPos0);
            ellipse1.SetPosition(xPos1, yPos1);
         }
        
      }
      break;
   
      case Object_MouseMove:   // called when mouse is over an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_MouseLeave:  // called when mouse leaves an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_LeftButtonDown:   // called when user left-clicks on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
         if (component == menuLabel)
         {
         
            int checkedIndex = 3 + MeineAkkorde.getTuningSystem();
            
            String pasteString;
            
            if (hasSceneMemory)
            {
               pasteString = "Paste Selected Scene";
            }
            else
            {
               pasteString = "{disabled} Paste Selected Scene";
            }
            
            String[] options = {
               
               "{sep}", // this is a separator line. 
               "{disabled}Available Tunings:", // {disabled} means your can't select this one
               "{sep}", // this is a separator line. 

                "Pythagorean (Medieval Standard Tuning)",
                "Quarter-Comma Meantone (Early Baroque Standard Tuning)",
               "{sep}", // this is a separator line. 
               
               "Copy Selected Scene",
               pasteString
            };
         
            int result = ShowDropDownMenu(options, checkedIndex, component);
            
            if (result == 3)
            {
               MeineAkkorde.setTuningSystem((short) 0);
               retuneAllScenes();
            }
            else if (result == 4)
            {
               MeineAkkorde.setTuningSystem((short) 1);
               retuneAllScenes();
            }
            else if (result == 6)
            {
               sceneToMemory(sceneIndex);
            }
            else if (result == 7)
            {
               if (hasSceneMemory) memoryToScene(sceneIndex);
               adjustSceneSelection();
            }
         }
      }
      break;
   
      case Object_LeftButtonUp:   // called when user releases left mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_RightButtonDown:   // called when user releases right mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {   
         if (component == oscType1Label)
         {
            int newtype = queryOscTypes(component);
            if (newtype >= 0 && newtype < NUM_OSC_TYPES && oscType1 != newtype)
            {
               CreateUndoNode("changeWaveType1", "Change Osc Type 1", oscType1, newtype);
               oscType1 = newtype;
               printOscTypes();
            }
         }
         else if (component == oscType2Label)
         {
            int newtype = queryOscTypes(component);
            if (newtype >= 0 && newtype < NUM_OSC_TYPES && oscType2 != newtype)
            {
               CreateUndoNode("changeWaveType2", "Change Osc Type 2", oscType2, newtype);
               oscType2 = newtype;
               printOscTypes();
            }
         }
         else if (component == oscType3Label)
         {
            int newtype = queryOscTypes(component);
            if (newtype >= 0 && newtype < NUM_OSC_TYPES && oscType3 != newtype)
            {
               CreateUndoNode("changeWaveType3", "Change Osc Type 3", oscType3, newtype);
               oscType3 = newtype;
               printOscTypes();
            }
         }      
      }
      break;
   
      case Object_RightButtonUp:   // called when user right-clicks on an object that receives mouse notifications
      {
      }
      break;
   
      case Object_LeftButtonDoubleClick: // called when user left-button double-clicks on an object that receives mouse notifications
      {
      }
      break;
   
      // Less common notifications:
   
      case Named_Timer:   // object contains a String with the name of the timer that has fired
      {
      }
      break;
   
      case Canvas_Painting:   // About to paint canvas.  object is a java.awt.Rectangle with painting boundaries
      {
      }
      break;
   
      case Canvas_Painted:   // Canvas painting is complete
      {
      }
      break;
   
      case Control_DragStart:    // A user has started dragging on a control that has been marked as draggable
      {
      }
      break;
   
      case Control_DragOn:       // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragOff:      // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragEnd:      // A user has ended their drag on a control that has been marked as draggable
      {
      }
      break;
   
      case Label_Changed:        // The text of an editable text control has changed
      {
      }
      break;
   
      case SoundPlayback_Start:   // A sound has begun playback
      {
      }
      break;
   
      case SoundPlayback_End:     // A sound has ended playback
      {
      }
      break;
   
      case Scrollbar_Position:    // longValue is the new scrollbar position
      {
      }
      break;
   
      case PolyVoices_Changed:    // longValue is the new number of poly voices
      {
      }
      break;
   
      case File_Dropped:     // 'object' is a String containing the file path
      {
      }
      break;
   
      case Preset_Loading_Start:   // called when preset loading begins
      {
      }
      break;
   
      case Preset_Loading_Finish:  // called when preset loading finishes
      {
      }
      break;
   
      case Variation_Loading_Start:    // sent when a variation is about to load
      {
      }
      break;
   
      case Variation_Loading_Finish:   // sent when a variation has just finished loading
      {
      }
      break;
   
      case Tempo_Changed:     // doubleValue is the new tempo
      {
      }
      break;
   
      case Randomized:     // called when the module's controls get randomized
      {
         init();
         printOscTypes();
         printTuningType();
         setVOctBase();
         lightLEDS();
         adjustSceneSelection();
      }
      break;
   
      case VariationListChanged:   // sent when a variation gets added, deleted, or renamed, or the variations list gets reordered
      {
      }
      break;
   
      case Key_Press:     // sent when module has keyboard focus and a key is pressed; object is a VoltageKeyPressInfo object
      {
      }
      break;
   
      case Reset:    // sent when the module has been reset to default settings
      {
         init();
         printOscTypes();
         printTuningType();
         setVOctBase();
         lightLEDS();
         adjustSceneSelection();
      }
      break;
   
      case Keyboard_NoteOn:   // sent when a note has been pressed on a VoltageKeyboard object. longValue is the note value ( 0-127 )
      {
      }
      break;
   
      case Keyboard_NoteOff:   // sent when a note has been released on a VoltageKeyboard object. longValue is the note value ( 0-127 )
      {
      }
      break;
   
      case Curve_Changed:   // sent when user has edited a curve's value. 'object' will be a VoltageCurve.CurveChangeNotification object.
      {
      }
      break;
   }

   return false;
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
   
   MySelector.processSample();
      
   if (sceneSelectJack.IsConnected())
   {
      double sceneSelectVal = sceneSelectJack.GetValue() * 1.6f;
	   sceneSelectVal = Math.round(Math.max(0.0f, Math.min(7.0f, sceneSelectVal)));
	   MySelector.processSelectVal(sceneSelectVal);
      actualSceneIndex = (int) sceneSelectVal;
   }
   else
   {   
      actualSceneIndex = sceneIndex;
   }

   /*long stopTime;
   long newProfVal;*/
   
   int remaining_samples = outputBuffer1.remaining();
   
   if (remaining_samples == 4)
   {   
      short t = MeineAkkorde.getTuningType();
      short t1 = (short) (t + 1);
      float interval1 = (float) sceneData[actualSceneIndex][0][t1];
      float interval2 = (float) sceneData[actualSceneIndex][1][t1];
      float interval3 = (float) sceneData[actualSceneIndex][2][t1];
      
      intervalState1 = intervalState1 < interval1 ? 
                        intervalState1 * (1 - glideUpValue)    + interval1 * glideUpValue:
                        intervalState1 * (1 - glideDownValue)  + interval1 * glideDownValue;
      intervalState2 = intervalState2 < interval2 ? 
                        intervalState2 * (1 - glideUpValue)    + interval2 * glideUpValue:
                        intervalState2 * (1 - glideDownValue)  + interval2 * glideDownValue;
      intervalState3 = intervalState3 < interval3 ? 
                        intervalState3 * (1 - glideUpValue)    + interval3 * glideUpValue:
                        intervalState3 * (1 - glideDownValue)  + interval3 * glideDownValue;
      
      ParameterBlock[0]  = intervalState1;
      ParameterBlock[1]  = intervalState2;
      ParameterBlock[2]  = intervalState3;

      double mod;
      float low_limit =  0.0f;
      float high_limit = 0.999999999999f;

      float resoXValModulated = resoXVal;
      resoXValModulated = resoXValModulated + (float) (0.2f * resoXModAmt.GetValue() * (resXModJack.GetValue()));
      finalResoXVal = resoXValModulated = Math.max(low_limit, Math.min(high_limit, resoXValModulated));

      float resoYValModulated = resoYVal;
      resoYValModulated = resoYValModulated + (float) (0.2f * resoYModAmt.GetValue() * (resYModJack.GetValue()));
      finalResoYVal = resoYValModulated = Math.max(low_limit, Math.min(high_limit, resoYValModulated));

      float onemresoDistrib = 1.0f - resoDistrib;
      
      float resoSum = 0.5f * (resoXValModulated + resoYValModulated);
      float resoValFixed = resoSum * resoDistrib;
      
      float onemResoXVal = 1.0f - resoXValModulated;
      float onemResoYVal = 1.0f - resoYValModulated;

      float resoValVariable1 = onemResoYVal;
      float resoValVariable2 = resoYValModulated * onemResoXVal;
      float resoValVariable3 = resoYValModulated * resoXValModulated;
      
      float resoVal1 = resoValFixed + (resoValVariable1 * onemresoDistrib);
      float resoVal2 = resoValFixed + (resoValVariable2 * onemresoDistrib);
      float resoVal3 = resoValFixed + (resoValVariable3 * onemresoDistrib);

      ParameterBlock[3]  = makeResonanceValue(resoVal1);
      ParameterBlock[4]  = makeResonanceValue(resoVal2);
      ParameterBlock[5]  = makeResonanceValue(resoVal3);

      float shapeXValModulated = shapeXVal;
      shapeXValModulated = shapeXValModulated + (float) (0.2f * shapeXModAmt.GetValue() * (shapeXModJack.GetValue()));
      finalShapeXVal = shapeXValModulated = Math.max(low_limit, Math.min(high_limit, shapeXValModulated));

      float shapeYValModulated = shapeYVal;
      shapeYValModulated = shapeYValModulated + (float) (0.2f * shapeYModAmt.GetValue() * (shapeYModJack.GetValue()));
      finalShapeYVal = shapeYValModulated = Math.max(low_limit, Math.min(high_limit, shapeYValModulated));

      float onemshapeDistib = 1.0f - shapeDistrib;
      
      float shapeSum = 0.5f * (shapeXValModulated + shapeYValModulated);
      float shapeValFixed = shapeSum * shapeDistrib;
      
      float onemShapeXVal = 1.0f - shapeXValModulated;
      float onemShapeYVal = 1.0f - shapeYValModulated;

      float shapeValVariable1 = onemShapeYVal;
      float shapeValVariable2 = shapeYValModulated * onemShapeXVal;
      float shapeValVariable3 = shapeYValModulated * shapeXValModulated;
      
      float shapeVal1 = shapeValFixed + (shapeValVariable1 * onemshapeDistib);
      float shapeVal2 = shapeValFixed + (shapeValVariable2 * onemshapeDistib);
      float shapeVal3 = shapeValFixed + (shapeValVariable3 * onemshapeDistib);
      
      ParameterBlock[6]  = shapeVal1;
      ParameterBlock[7]  = shapeVal2;
      ParameterBlock[8]  = shapeVal3;

      ParameterBlock[9]  = (float) oscType1;
      ParameterBlock[10] = (float) oscType2;
      ParameterBlock[11] = (float) oscType3;
      
      MyOscillator.processParameters();

		// set pitch ....
		
      double fm = oned5 * fmInput.GetValue() * fmModAmountValue;

      double pitchCV = pitchInput.GetValue(); 
      
      pitchCV += fm; 
      
      MyOscillator.tuneInHZ(Math.max(0, Math.min(2640, VoctBase * Math.pow(2, pitchCV))));

   }
   else if (remaining_samples == 3)
   {   
      MyOscillator.processBufferA(outputBuffer1);
   }
   else if (remaining_samples == 2)
   {
      MyOscillator.processBufferB(outputBuffer2);
   }
   else if (remaining_samples == 1)
   {
      MyOscillator.processBufferC(outputBuffer3);
   }
   else if (remaining_samples == 0)
   {
      /* long startTime1 = System.nanoTime(); */
      
      MyOscillator.postprocess1(outputBuffer1);
      MyOscillator.postprocess2(outputBuffer2);
      MyOscillator.postprocess3(outputBuffer3);
                  
      /*
      stopTime = System.nanoTime();
      newProfVal = stopTime - startTime1;
      profVal2 = (long) (newProfVal * 0.0001 + profVal2 * 0.9999); */
   }

   short NoiseFloor = MyUtilities.GetRandomShort();
   int intNoiseFloor = (int) (NoiseFloor) & 0xFFFF;
   
   int IntSample1 = ((int) (outputBuffer1.shift()) << 16) | (intNoiseFloor);
   double outSample1 = (double) IntSample1 * fived7FFFFFFF;
   outputJack_1.SetValue(outSample1);

   int IntSample2 = ((int) (outputBuffer2.shift()) << 16) | (intNoiseFloor);
   double outSample2 = (double) IntSample2 * fived7FFFFFFF;
   outputJack_2.SetValue(outSample2);

   int IntSample3 = ((int) (outputBuffer3.shift()) << 16) | (intNoiseFloor);
   double outSample3 = (double) IntSample3 * fived7FFFFFFF;
   outputJack_3.SetValue(outSample3);
   
   return;

   //[/user-ProcessSample]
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
   if (component == Interval1Knob)
   {
      double val = Interval1Knob.GetValue();
      return translateToInterval(val);
   }
   else if (component == Interval2Knob)
   {
      double val = Interval2Knob.GetValue();
      return translateToInterval(val);
   }
   else if (component == Interval3Knob)
   {
      double val = Interval3Knob.GetValue();
      return translateToInterval(val);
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
   
   if (undoType == "changeFootState")
   {   
      foot_state = (byte) newValue; 
      setVOctBase();
      lightLEDS();
   }
   else if (undoType == "changeWaveType1")
   {   
      oscType1 = (int) newValue; 
      printOscTypes();
   }
   else if (undoType == "changeWaveType2")
   {   
      oscType2 = (int) newValue; 
      printOscTypes();
   }
   else if (undoType == "changeWaveType3")
   {   
      oscType3 = (int) newValue; 
      printOscTypes();
   }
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

   Properties prop = new Properties();
   
   prop.setProperty("Info", "Hypersemmel");

   int intVal;
   float floatVal;
   
   String sKey;
   String vKey;

   writeIntKey(prop, foot_state, "footState");
   
   writeIntKey(prop, oscType1, "oscType1");
   writeIntKey(prop, oscType2, "oscType2");
   writeIntKey(prop, oscType3, "oscType3");

   writeIntKey(prop, sceneIndex, "sceneIndex");

   writeIntKey(prop, MeineAkkorde.getTuningType(), "tuningType");
   writeIntKey(prop, MeineAkkorde.getTuningSystem(), "tuningSystem");
         
   for (int i = 0; i < 8; i++)
   {
      for (int j = 0; j < 3; j++)
      {
         writeDoubleKey(prop, sceneData[i][j][0], new String("sceneData_" + i + "_" + j + "_0"));
      }
   }
   
   try
   {
      ByteArrayOutputStream bos = new ByteArrayOutputStream();
      ObjectOutputStream oos = new ObjectOutputStream(bos);
      oos.writeObject(prop);
      oos.flush();
      return bos.toByteArray();
   }
   catch (IOException ex)
   {
      // debugText = "Unsemmel";
      return null;
   }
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

   Properties prop = new Properties();
      
   boolean loaded = false;   
   
   try
   {
      ByteArrayInputStream bis = new ByteArrayInputStream(stateInfo);
      ObjectInputStream ois = new ObjectInputStream(bis);
      prop = (Properties) ois.readObject();
      loaded = true;  
   }
   catch (IOException ex)
   {
      init();
   }
   catch (ClassNotFoundException ex)
   {
      init();
   }
   
   String version = prop.getProperty("Info");
      
   if (loaded)
   {
      foot_state = (byte) readIntKey(prop, "footState");
      
      oscType1 = readIntKey(prop, "oscType1");  
      oscType1 = Math.max(0, Math.min(NUM_OSC_TYPES -1, oscType1));
      
      oscType2 = readIntKey(prop, "oscType2");
      oscType2 = Math.max(0, Math.min(NUM_OSC_TYPES -1, oscType2));
      
      oscType3 = readIntKey(prop, "oscType3");
      oscType3 = Math.max(0, Math.min(NUM_OSC_TYPES -1, oscType3));
      
      sceneIndex = readIntKey(prop, "sceneIndex");

      MeineAkkorde.setTuningType((short) readIntKey(prop, "tuningType"));
      MeineAkkorde.setTuningSystem((short) readIntKey(prop, "tuningSystem"));
      
      for (int i = 0; i < 8; i++)
      {
         for (int j = 0; j < 3; j++)
         {
            sceneData[i][j][0] = readDoubleKey(prop, new String("sceneData_" + i + "_" + j + "_0") );
         }
      }
      retuneAllScenes();

   }

   printOscTypes();
   printTuningType();
   setVOctBase();
   lightLEDS();
   adjustSceneSelection();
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
private VoltageButton modeButtonMinus;
private VoltageButton modeButtonPlus;
private VoltageSlider slider2;
private VoltageSlider slider1;
private VoltageLED LED_2;
private VoltageLED LED_4;
private VoltageLED LED_8;
private VoltageLED LED_16;
private VoltageLED LED_32;
private VoltageLabel text32Foot;
private VoltageButton button32Foot;
private VoltageButton button2Foot;
private VoltageButton button4Foot;
private VoltageButton button8Foot;
private VoltageButton button16Foot;
private VoltageLabel textLabel12;
private VoltageLabel textLabel11;
private VoltageLabel textLabel8;
private VoltageLabel textLabel6;
private VoltageToggle sceneButton8;
private VoltageToggle sceneButton7;
private VoltageToggle sceneButton6;
private VoltageToggle sceneButton5;
private VoltageToggle sceneButton4;
private VoltageToggle sceneButton3;
private VoltageToggle sceneButton2;
private VoltageToggle sceneButton1;
private VoltageLabel menuLabel;
private VoltageAudioJack shapeYModJack;
private VoltageAudioJack resYModJack;
private VoltageKnob resoYModAmt;
private VoltageKnob resoYKnob;
private VoltageKnob shapeYKnob;
private VoltageLabel oscType3Label;
private VoltageLabel modModeLabelB_8;
private VoltageLabel modModeLabelB_7;
private VoltageLabel modModeLabelB_6;
private VoltageLabel modModeLabelB_5;
private VoltageLabel oscType2Label;
private VoltageLabel modModeLabelB_4;
private VoltageLabel modModeLabelB_3;
private VoltageButton filterMode3Button;
private VoltageButton filterMode2Button;
private VoltageButton filterMode1Button;
private VoltageKnob fmModAmt;
private VoltageAudioJack fmInput;
private VoltageLabel textLabel18;
private VoltageLabel textLabel20;
private VoltageLabel textLabel21;
private VoltageLabel textLabel17;
private VoltageLabel textLabel16;
private VoltageKnob glideDown;
private VoltageKnob glideUp;
private VoltageKnob resoXKnob;
private VoltageKnob shapeXKnob;
private VoltageLabel oscType1Label;
private VoltageLabel tuningDisplay;
private VoltageAudioJack shapeXModJack;
private VoltageAudioJack resXModJack;
private VoltageAudioJack outputJack_2;
private VoltageAudioJack outputJack_3;
private VoltageAudioJack outputJack_1;
private VoltageAudioJack pitchInput;
private VoltageKnob shapeYModAmt;
private VoltageKnob shapeXModAmt;
private VoltageKnob resoXModAmt;
private VoltageKnob Interval2Knob;
private VoltageKnob Interval3Knob;
private VoltageKnob Interval1Knob;
private VoltageLabel textLabel19;
private VoltageRectangle sceneMarker7;
private VoltageRectangle sceneMarker1;
private VoltageRectangle sceneMarker3;
private VoltageRectangle sceneMarker4;
private VoltageRectangle sceneMarker5;
private VoltageRectangle sceneMarker8;
private VoltageRectangle sceneMarker2;
private VoltageLabel textLabelClock_2;
private VoltageAudioJack sceneSelectJack;
private VoltageRectangle sceneMarker6;
private VoltageRectangle rectangle5;
private VoltageEllipse ellipse0;
private VoltageEllipse ellipse1;
private VoltageRectangle rectangle3;
private VoltageRectangle rectangle4;


//[user-code-and-variables]    Add your own variables and functions here

SceneSelector MySelector = new SceneSelector();
Akkorde MeineAkkorde = new Akkorde();

final short NUM_OSC_TYPES = 14;

private final int NUM_GLOBALS = 5;

private RingBufferFloat outputBuffer1;
private RingBufferFloat outputBuffer2;
private RingBufferFloat outputBuffer3;

private DSPUtilities MyUtilities = new DSPUtilities();

private final float fived7FFFFFFF = 5.0f / 0x7FFFFFFF;

// ...................................

private final int NUM_PARAMETERS = 15;

private float[] ParameterBlock = new float[NUM_PARAMETERS];

private Renderer[] myRenderers = 
   { 
      new PhaseDistortionRenderer(), 
      new SineTriangleRenderer(),
      new VOSIMRenderer(),
      new FormanticRenderer(), 
      new HarmonicsRenderer(),
      new PhMRenderer(),
      new FeedbackPhMRenderer(),
      new ChaoticFeedbackPhMRenderer(),
      new FilteredNoiseRenderer(),
      new TwinPeaksNoiseRenderer(),
      new ParticleNoiseRenderer()
   };

private TripleMacroOscillatorFramework MyOscillator = new TripleMacroOscillatorFramework(myRenderers, ParameterBlock);

// ...................................

float resoDistrib = 0.5f;
float shapeDistrib = 0.5f;

float resoXVal = 0.0f;
float resoYVal = 0.0f;

float shapeXVal = 0.0f;
float shapeYVal = 0.0f;

// ...................................

float targetInterval1 = 1.0f;
float targetInterval2 = 1.0f;
float targetInterval3 = 1.0f;

float intervalState1 = 1.0f;
float intervalState2 = 1.0f;
float intervalState3 = 1.0f;

// ...................................

private byte foot_state = 2;
private byte old_foot_state = 2;

private float fmModAmountValue = 0.0f;
private float glideUpValue = 0.0f;
private float glideDownValue = 0.0f;

private int oscType1 = 0;
private int oscType2 = 0;
private int oscType3 = 0;

// ...................................

private double[][][] sceneData = new double[8][3][5]; 
private int sceneIndex = 0;
private int actualSceneIndex = 0;

// ...................................

long timerCounter = 0L;

float finalResoXVal = 0.0f;
float finalResoYVal = 0.0f;
float finalShapeXVal = 0.0f;
float finalShapeYVal = 0.0f;

float displayedResoXVal = 0.0f;
float displayedResoYVal = 0.0f;
float displayedShapeXVal = 0.0f;
float displayedShapeYVal = 0.0f;

// ...................................


private void init()
{  
   MySelector.init();
   
   foot_state = 2;
   old_foot_state = 2;

   oscType1 = 0;
   oscType2 = 0;
   oscType3 = 0;

   sceneIndex = 0;
   MeineAkkorde.setTuningType((short) 1);

   MySelector.setSceneButton(0, sceneButton1);
   MySelector.setSceneButton(1, sceneButton2);
   MySelector.setSceneButton(2, sceneButton3);
   MySelector.setSceneButton(3, sceneButton4);
   MySelector.setSceneButton(4, sceneButton5);
   MySelector.setSceneButton(5, sceneButton6);
   MySelector.setSceneButton(6, sceneButton7);
   MySelector.setSceneButton(7, sceneButton8);
   
   MySelector.setSceneValue(0, (byte) 0);
   MySelector.setSceneValue(1, (byte) 1);
   MySelector.setSceneValue(2, (byte) 2);
   MySelector.setSceneValue(3, (byte) 3);
   MySelector.setSceneValue(4, (byte) 4);
   MySelector.setSceneValue(5, (byte) 5);
   MySelector.setSceneValue(6, (byte) 6);
   MySelector.setSceneValue(7, (byte) 7);
   
   MySelector.setTemporarySceneMarker(0, sceneMarker1);
   MySelector.setTemporarySceneMarker(1, sceneMarker2);
   MySelector.setTemporarySceneMarker(2, sceneMarker3);
   MySelector.setTemporarySceneMarker(3, sceneMarker4);
   MySelector.setTemporarySceneMarker(4, sceneMarker5);
   MySelector.setTemporarySceneMarker(5, sceneMarker6);
   MySelector.setTemporarySceneMarker(6, sceneMarker7);
   MySelector.setTemporarySceneMarker(7, sceneMarker8);
   
   for (int i = 0; i < 8; i++)
   {
      for (int j = 0; j < 3; j++)
      {
         sceneData[i][j][0] = 0.0f;
         sceneData[i][j][1] = 1.0f;
         sceneData[i][j][2] = 1.0f;
         sceneData[i][j][3] = 1.0f;
         sceneData[i][j][4] = 1.0f;
      }
   }
   
}

private void retuneOneScene(int sceneIndex, int oscIndex, double value)
{      
   sceneData[sceneIndex][oscIndex][0] = value;
   sceneData[sceneIndex][oscIndex][1] = MeineAkkorde.calculateIntervalFree(value);
   sceneData[sceneIndex][oscIndex][2] = MeineAkkorde.calculateIntervalChromatic(value);
   sceneData[sceneIndex][oscIndex][3] = MeineAkkorde.calculateIntervalEnharmonic(value);
   sceneData[sceneIndex][oscIndex][4] = MeineAkkorde.calculateIntervalPartch(value);
}

private void retuneAllScenes()
{      
   for (int i = 0; i < 8; i++)
   {
      for (int j = 0; j < 3; j++)
      {
         double val = sceneData[i][j][0];
         retuneOneScene(i, j, val);
      }
   }
}

private boolean hasSceneMemory = false;

private double[] sceneMemory = new double[3]; 

private void sceneToMemory(int num)
{
   for (int j = 0; j < 3; j++)
   {
      sceneMemory[j] = sceneData[num][j][0];
   }
   hasSceneMemory = true;
}

private void memoryToScene(int num)
{
   for (int j = 0; j < 3; j++)
   {
      retuneOneScene(num, j, sceneMemory[j]);
   }
}

// ...................................


private float makeResonanceValue(double val)
{
   return 1.0f + (float) val * 24.0f;
}

private String translateToInterval(double val)
{
   return MeineAkkorde.translateToInterval(val, pitchInput.IsConnected());
}

private double semitoneToRatio(double semi)
{
   if (semi >= 0)
   {
      return Math.pow(2, semi / 12.0);
   }
   else
   {
      return 1.0f / Math.pow(2, Math.abs(semi) / 12.0);
   }
}

private double ratioToSemitone(double ratio)
{
   return 12.0f * Math.log(ratio) / Math.log(2);
}

double commaDown = 80.0f / 81.0f;
double commaUp = 81.0f / 80.0f;

double debugVal = 0.0f;

final float oned5 = 1.0f / 5.0f;

float profVal1 = 0;
float profVal2 = 0;
float profVal3 = 0;
float profVal4 = 0;

private double VoctBase = 65.4063913251497;

private void adjustRenderers()
{
   if (oscType1 >= 4)
   {
      MyOscillator.setAIndex(1 + (oscType1 - 4));
   }
   else
   {
      MyOscillator.setAIndex(0);
   }
   
   if (oscType2 >= 4)
   {
      MyOscillator.setBIndex(1 + (oscType2 - 4));
   }
   else
   {
      MyOscillator.setBIndex(0);
   }
   
   if (oscType3 >= 4)
   {
      MyOscillator.setCIndex(1 + (oscType3 - 4));
   }
   else
   {
      MyOscillator.setCIndex(0);
   }
}

private void printOscType(int type, VoltageLabel label)
{
   if      (type < 1)   label.SetText("LP");
   else if (type < 2)   label.SetText("HP");
   else if (type < 3)   label.SetText("BP");
   else if (type < 4)   label.SetText("BR"); 
   else if (type < 5)   label.SetText("FLD");
   else if (type < 6)   label.SetText("VOS");
   else if (type < 7)   label.SetText("FOF");
   else if (type < 8)   label.SetText("ADD");
   else if (type < 9)   label.SetText("LNP");
   else if (type < 10)  label.SetText("SFP");
   else if (type < 11)  label.SetText("DFP");
   else if (type < 12)  label.SetText("SFL");
   else if (type < 13)  label.SetText("DFL");
   else label.SetText("PRT");  
}

private void printOscTypes()
{
   printOscType(oscType1, oscType1Label);
   printOscType(oscType2, oscType2Label);
   printOscType(oscType3, oscType3Label);
   adjustRenderers();
}

private void printTuningType()
{
   tuningDisplay.SetText(MeineAkkorde.printTuningName(MeineAkkorde.getTuningType()));
}


private void setVOctBase()
{
   switch (foot_state)
   {
      case 0:  VoctBase = 65.4063913251497 / 4.0f; break;
      case 1:  VoctBase = 65.4063913251497 / 2.0f; break;
      case 2:  VoctBase = 65.4063913251497;        break;
      case 3:  VoctBase = 65.4063913251497 * 2.0f; break;
      default: VoctBase = 65.4063913251497 * 4.0f; break;
   }
}

private void lightLEDS()
{
   LED_32.SetValue(foot_state == 0 ? 1.0f : 0.0f);
   LED_16.SetValue(foot_state == 1 ? 1.0f : 0.0f);
   LED_8.SetValue(foot_state == 2 ? 1.0f : 0.0f);
   LED_4.SetValue(foot_state == 3 ? 1.0f : 0.0f);
   LED_2.SetValue(foot_state == 4 ? 1.0f : 0.0f);
}

// private int nextSceneIndex = -1;

private void adjustSceneSelection()
{
   for (int i = 0; i < 8; i++)
   {
      if (MySelector.getSceneButtonValue(i) > 0.0f)
      {
         sceneIndex = i;
         MySelector.setSelectedSceneNumber((byte) sceneIndex);
         
         if (sceneData[i][0][0] >= -12.0f)
         {
            Interval1Knob.SetValueNoNotification(sceneData[i][0][0], true);
         }
         if (sceneData[i][1][0] >= -12.0f)
         {
            Interval2Knob.SetValueNoNotification(sceneData[i][1][0], true);
         }
         if (sceneData[i][2][0] >= -12.0f)
         {
            Interval3Knob.SetValueNoNotification(sceneData[i][2][0], true);
         }
         break;         
      }
   }
}

/*
private void adjustKnobRange()
{
   int t = MeineAkkorde.getTuningType();
   if (t == 0)
   {
      Interval1Knob.SetRange( -12.0, 12.0, 0.0, false, 0 );
   }
   else if (t == 1)
   {
      Interval1Knob.SetRange( -12.0, 12.0, 0.0, false, 24 );
   }
   else if (t == 2)
   {
      Interval1Knob.SetRange( -12.0, 12.0, 0.0, false, 24 );
   }
*/

// ----------------------------------------------------------------------


private void writeBoolKey(Properties prop, boolean b, String s)
{
   int intVal = b ? 1  : 0;
   String sKey = new String( s );
   String vKey = String.valueOf(intVal);
   prop.setProperty(sKey, vKey);
}

private boolean readBoolKey(Properties prop, String s)
{
   String sKey = new String( s );
   String vKey = prop.getProperty(sKey);
   if (vKey != null)
   {
      int intVal = Integer.parseInt(vKey);
      return intVal != 0;
   }
   else
   {
      return false;
   }
}

private void writeIntKey(Properties prop, int i, String s)
{
   String sKey = new String( s );
   String vKey = String.valueOf(i);
   prop.setProperty(sKey, vKey);
}

private int readIntKey(Properties prop, String s)
{
   String sKey = new String( s );
   String vKey = prop.getProperty(sKey);
   if (vKey != null)
   {
      int intVal = Integer.parseInt(vKey);
      return intVal;
   }
   else
   {
      return 0;
   }
}

private void writeFloatKey(Properties prop, float f, String s)
{
   String sKey = new String( s );
   String vKey = String.valueOf(f);
   prop.setProperty(sKey, vKey);
}

private float readFloatKey(Properties prop, String s)
{
   String sKey = new String( s );
   String vKey = prop.getProperty(sKey);

   if (vKey != null)
   {
      float floatVal = Float.parseFloat(vKey);
      return floatVal;
   }
   else
   {
      return 0.0f;
   }
}

private void writeDoubleKey(Properties prop, double d, String s)
{
   String sKey = new String( s );
   String vKey = String.valueOf(d);
   prop.setProperty(sKey, vKey);
}

private double readDoubleKey(Properties prop, String s)
{
   String sKey = new String( s );
   String vKey = prop.getProperty(sKey);

   if (vKey != null)
   {
      double doubleVal = Double.parseDouble(vKey);
      return doubleVal;
   }
   else
   {
      return 0.0f;
   }
}

public int queryOscTypes(VoltageComponent component)
{
   String[] options = {
                 
                  "{{Phase Distorion}} Lowpass",            // 0
                  "{{Phase Distorion}} Highpass",           // 1
                  "{{Phase Distorion}} Bandpass",           // 2
                  "{{Phase Distorion}} Notch",              // 3
                  "Wavefolding",                            // 4
                  "{{Vowels}} VOSIM",                       // 5
                  "{{Vowels}} FOF",                         // 6
                  "Additive",                               // 7
                  "{{Phase Modulation}} Linear",            // 8
                  "{{Phase Modulation}} Single Feedback",   // 9
                  "{{Phase Modulation}} Dual Feedback",     // 10
                  "{{Noise}} Single Filter",                // 11
                  "{{Noise}} Dual Filter",                  // 12
                  "{{Noise}} Particles"                     // 13
               };
               
    return ShowDropDownMenu(options, -1, component);
}


/* ***************************************************************************



*************************************************************************** */



//[/user-code-and-variables]
}

 