package com.makemoremoney.simpledelaydoubleclass;

public class SimpleDelayDouble
{

	public double   	Samplerate;
	public int        bufferSize;

	public double[]   Buffer;
	public int        Offset;
	public int			DelaySamples;
	public float   	DelayTime;
	
	private void _erase()
	{
      for (int i = 0; i < bufferSize; i++) 
      {
	      Buffer[i] = 0.0f;
 	   }
	}
	
	public SimpleDelayDouble(int maxsamples, double sr)
	{
   	Samplerate = sr;

		double srrelfac = sr / 44100.0f;
      bufferSize = (int) (srrelfac * maxsamples);
      Buffer = new double[bufferSize];
      _erase();
      DelaySamples = Offset = 0;
      DelayTime = 0.0f;
    }
    
    private void setDelaySamples(int Samples)
    {
      Samples = Math.max(MINDELAYSAMPLES, Samples);
      Samples = Math.min(bufferSize - 1, Samples);
      if (Samples != DelaySamples)
      {
         DelaySamples = Samples;
    	   _erase();
         DelayTime = (float) (1000.0f * DelaySamples / Samplerate);
         Offset = 0;
      }
    }
    
    public void changeDelaySamples(int Samples)
    {
    }

    public void erase()
    {
    	_erase();
    }

	public final int MINDELAYSAMPLES = 4;	

}

/*
#ifndef DELAYVORLAGEN_H
#define DELAYVORLAGEN_H

#include <windows.h>
#include "../../../../C-Includes/AlignedMalloc.h"
#include "../../../../C-Includes/Macros.h"
#include "../../../../Cpp-Includes/CppMath.hpp"
#include "../DSP-Funktionen.hpp"
#include "Taps.hpp"

struct quadrofloat
{
    float f[4];
};

#define MINDELAYSAMPLES 16

template <typename T>
class PrimitivesDelay
{
    protected:
    T*          Puffer;
    int         Puffergroesse;
    int         Offset;
    
    public:
    int         DelaySamples;
    
    PrimitivesDelay(int maxsamples)
    {
        Puffergroesse = maxsamples;
        Puffer = (T*) aligned_malloc(Puffergroesse * sizeof(T), 16);
        fluten();
        DelaySamples = Offset = 0;
    };

    virtual ~PrimitivesDelay()
    {
        aligned_free(Puffer);
    };    

    virtual void SetzeDelaySamples(int Samples)
    {
        Samples = maximum(MINDELAYSAMPLES, Samples);
        Samples = minimum(Puffergroesse - 1, Samples);
        if (Samples != DelaySamples)
        {
            DelaySamples = Samples;
            fluten();
            //DelayZeit = 1000.0f * DelaySamples / Samplerate;
            Offset = 0;
        }
    };
    
    void fluten()
    {
        for (int i = 0; i < Puffergroesse; i++) Puffer[i] = T();
    };
};

inline float srrelfac(int sr) { return fi2s(sr) / 44100.0f; };

template <typename T>
class EinfachesDelay
{
    protected:
    int         Samplerate;
    T*          Puffer;
    int         Puffergroesse;
    int         Offset;

    public:
    int         DelaySamples;
    float       DelayZeit;

    EinfachesDelay(int maxsamples, int sr) : Samplerate(sr)
    {
        if (sr == 44100.0f) Puffergroesse = maxsamples;
        else                Puffergroesse = fd2i(srrelfac(sr) * maxsamples);
        Puffer = (T*) aligned_malloc(Puffergroesse * sizeof(T), 16);
        fluten();
        DelaySamples = Offset = 0;
        DelayZeit = 0.0f;
    };

    virtual ~EinfachesDelay()
    {
        aligned_free(Puffer);
    };


    void SetzeDelayMillisekunden(float Msec)
    {
        int nDelaySamples = fd2i(Msec / 1000.0 * Samplerate);
        SetzeDelaySamples(nDelaySamples);
    };

    virtual void SetzeDelayProzent(float Prozent)
    {
        int nDelaySamples = fd2i(Puffergroesse * Prozent);
        SetzeDelaySamples(nDelaySamples);
    };

    float ermittle_DelayZeit() { return DelayZeit; }; // in Millisekunden
    
    void fluten()
    {
        for (int i = 0; i < Puffergroesse; i++) Puffer[i] = T();
    };
};

#include "Taps.hpp"

#define AP_Feedback 0.7f

template <typename T>
class ReverbDelay : public EinfachesDelay<T>
{
    public:
    float Kammcoef;
    float Filterpluspol, Filterminuspol;
    
    void SetzeKammfilterzeit(float Zeit)
    {
        Kammcoef = pow(10., (-3.0 * (double) EinfachesDelay<T>::DelaySamples / (Zeit * EinfachesDelay<T>::Samplerate)));
    };

    void SetzeFilterpol(float f)
    {
        Filterpluspol   = f * 0.5f;
        Filterminuspol  = 1.0f - Filterpluspol;
    };

    double  FilterHist;
    float   jetzige_Groesse;

    ReverbDelay(int maxsamples, int sr) : EinfachesDelay<T>(prim(srrelfac(sr) * maxsamples), 44100.0f)
    {
        Kammcoef = 0.5f;
        FilterHist = 0.0f;
        Filterpluspol = 0.0f; 
        Filterminuspol = 1.0f;
        jetzige_Groesse = 0.0f;
        this->SetzeDelayProzent(1.0f);
    };

    virtual ~ReverbDelay() {};
    
    inline T* Position() ALWAYS_INLINE
    { 
        return &(EinfachesDelay<T>::Puffer[EinfachesDelay<T>::Offset]); 
    };

    inline void Fortschritt() ALWAYS_INLINE 
    { 
        EinfachesDelay<T>::Offset++; 
        if (UNLIKELY(EinfachesDelay<T>::Offset >= EinfachesDelay<T>::DelaySamples)) 
        {
            EinfachesDelay<T>::Offset = 0;
        }
    };
    
    inline T Allpass_1o(const T Eingang)
    {
        T* lpx = Position();
        T x = *lpx;
        *lpx = Eingang - x * AP_Feedback;
        x += *lpx * AP_Feedback;
        Fortschritt();
        return x;
    };

    inline T Allpass_1o(const T Eingang, const T fb)
    {
        T* lpx = Position();
        T x = *lpx;
        *lpx = Eingang - x * fb;
        x += *lpx * fb;
        Fortschritt();
        return x;
    };      

    inline T Allpass_2o(ReverbDelay* rd, const T Eingang, const T g1, const T g2)
    {
        T* lpx1 = Position();
        T* lpx2 = rd->Position();
        T x1 = *lpx1;
        T x2 = *lpx2;
        T temp1 = x1 - x2 * g2;
        *lpx2 = temp1;
        temp1 *= g2;
        temp1 += x2;
        T temp2 = Eingang - temp1 * g1;
        *lpx1 = temp2;
        Fortschritt();
        rd->Fortschritt();
        x2 += temp2 * g1;
        return x2;
    };

    inline T Kammfilter(const T Eingang) ALWAYS_INLINE
    {
        T* lpx = Position();
        T x = *lpx;
        FilterHist += (x - FilterHist) * Filterminuspol;
        *lpx = Eingang + FilterHist * Kammcoef;
        Fortschritt();
        return x;
    };

    virtual void SetzeDelaySamples(int Samples)
    {
        Samples = prim(Samples);
        EinfachesDelay<T>::SetzeDelaySamples(Samples);
    };
    
    virtual void SetzeDelayProzent(float Prozent)
    {
        if (Prozent == jetzige_Groesse) return; 
        jetzige_Groesse = Prozent;
        EinfachesDelay<T>::DelaySamples = fd2i(EinfachesDelay<T>::Puffergroesse * Prozent);
        this->SetzeDelaySamples(EinfachesDelay<T>::DelaySamples);
    };
};

template <typename T>
class EinfachesFeedbackDelay : public EinfachesDelay<T>
{
    protected:
    float Feedback;

    public:
    EinfachesFeedbackDelay(int maxsamples, int sr) : EinfachesDelay<T>(maxsamples, sr)
    {
        Feedback = 0.1f;
    };

    virtual ~EinfachesFeedbackDelay() {};

    inline T prozessiereSample(T Sample) ALWAYS_INLINE
    {
        T Eintrag = EinfachesDelay<T>::Puffer[EinfachesDelay<T>::Offset];
        EinfachesDelay<T>::Puffer[EinfachesDelay<T>::Offset++] = add_dc(Sample + Eintrag * Feedback);
        if (UNLIKELY(EinfachesDelay<T>::Offset >= EinfachesDelay<T>::DelaySamples)) 
        {
            EinfachesDelay<T>::Offset = 0;
        }
        return Eintrag; 
    };

    void  SetzeFeedback(float f) { Feedback = f; };
    float HoleFeedback()         { return Feedback; };
};

inline double fastclipper_auf_2(double x)
{
	return (x / (1.0f + 0.004f * (x * x * x * x)));
};

template <typename T>
class EinfachesFeedbackDelaySaturierend : public EinfachesFeedbackDelay<T>
{
	public:
    EinfachesFeedbackDelaySaturierend(int maxsamples, int sr) : EinfachesFeedbackDelay<T>(maxsamples, sr)
    {
    	EinfachesFeedbackDelay<T>::Feedback = 0.1f;
    };

    virtual ~EinfachesFeedbackDelaySaturierend() {};
    
    inline T prozessiereSample(T Sample) ALWAYS_INLINE
    {
        T Eintrag = EinfachesDelay<T>::Puffer[EinfachesDelay<T>::Offset];
        EinfachesDelay<T>::Puffer[EinfachesDelay<T>::Offset++] = add_dc(fastclipper_auf_2(Sample + Eintrag * EinfachesFeedbackDelay<T>::Feedback));
        if (UNLIKELY(EinfachesDelay<T>::Offset >= EinfachesDelay<T>::DelaySamples)) 
        {
            EinfachesDelay<T>::Offset = 0;
        }
        return Eintrag; 
    };
};

// Ab hier nur noch Double-Delays ................

// Einfaches Delay z.B. zur Dekorrelation in Diffusionsnetzwerken //

class StatischesDelay : public EinfachesDelay<double>
{
    public:
    double FilterHist;
    
    StatischesDelay(int maxsamples, int sr) : EinfachesDelay<double>(maxsamples, sr)
    {
        FilterHist = 0.0f;
        this->SetzeDelaySamples(maxsamples - 1);
    }

    virtual ~StatischesDelay() {};
    
    inline double lesen() 
    { 
        return Puffer[Offset]; 
    };

    inline void schreiben(double d) 
    { 
        Puffer[Offset++] = d; 
        if (UNLIKELY(Offset >= DelaySamples)) Offset = 0;
    };

    inline double prozessiere(const double Eingang) ALWAYS_INLINE
    {
        schreiben(Eingang);
        return lesen();
    };

    inline double Allpass(const double Eingang) ALWAYS_INLINE
    {
        double Gelesen = lesen();
        double Temp = Eingang - Gelesen * AP_Feedback;
        schreiben(add_dc(Temp));
        return Gelesen + Temp * AP_Feedback;
    };

    virtual void SetzeDelaySamples(int Samples)
    {
        Samples = prim(Samples);
        EinfachesDelay<double>::SetzeDelaySamples(Samples);
    };
    
    void SetzeDelayMillisekunden(float Msec)
    {
        int nDelaySamples = fd2i(Msec / 1000.0 * Samplerate);
        this->SetzeDelaySamples(nDelaySamples);
    };

    virtual void SetzeDelayProzent(float Prozent)
    {
        int nDelaySamples = fd2i(Puffergroesse * Prozent);
        this->SetzeDelaySamples(nDelaySamples);
    };
};

DELAYVORLAGEN_H */

