import { Text, View, TextInput, TouchableOpacity, ImageBackground, Image, Alert } from 'react-native';
import Toast from 'react-native-toast-message'
import { useState } from 'react';
import { styles } from '../styles';       
import { sendOTP } from '../api/authApi'; 

export default function LoginScreen({ navigation }) {
    const [selected, setSelected] = useState('admin');
    
    const [contect_no, setcontect_no] = useState('')      
    const [error, setError] = useState('')      
    const [loading, setLoading] = useState(false)
    
    async function handleSendOTP() {
        setError('')
        if (contect_no === '')  {
            setError('Please enter phone number')
            return  
        }
        if (contect_no.length !== 10) {
            setError('Please enter valid 10 digit number')
            return
        }
        setLoading(true)
        try{
            const message = await sendOTP(contect_no, selected) 
            Toast.show({  type: 'success', text1: message, visibilityTime: 2000})
            
            navigation.navigate('OTPScreen', { contect_no:contect_no, role: selected })
        }
        catch (err) {
            setError(err.message)  // API failed! show error
        }
    setLoading(false)  // enable button again
    }

    return (
    <ImageBackground source={require('../assets/bg.jpg')} style={styles.background} resizeMode="cover">
      <View style={styles.container}>
        <View style={styles.loginBox}>
          <Text style={styles.title}>Employee & Project Management</Text>
          <Image source={require('../assets/p1.png')} style={styles.img1} resizeMode="contain" />

          <View style={styles.toggleRow}>
            <TouchableOpacity
              style={[styles.toggleBtn, selected === 'admin' && styles.activeBtn]}
              onPress={() => setSelected('admin')}>
              <Text style={[styles.toggleText, selected === 'admin' && styles.activeText]}>Admin</Text>
            </TouchableOpacity>

            <TouchableOpacity
              style={[styles.toggleBtn, selected === 'employee' && styles.activeBtn]}
              onPress={() => setSelected('employee')}>
              <Text style={[styles.toggleText, selected === 'employee' && styles.activeText]}>Employee</Text>
            </TouchableOpacity>
          </View>

          {/* TextInput now connected to phone state */}
          <TextInput style={styles.input} placeholder="+91 Enter number" placeholderTextColor="#7f8c8d" keyboardType="numeric"
            maxLength={10} value={contect_no}  onChangeText={setcontect_no}  
          />

          {/* error message - only shows when error state has text */}
          {error !== '' &&
            <Text style={{ color: 'red', marginBottom: 10 }}>{error}</Text>
          }

          {/* Button now connected to handleSendOTP function */}
          <TouchableOpacity style={styles.button} onPress={handleSendOTP} disabled={loading}> 
            <Text style={styles.buttonText}>
              {loading ? 'Sending...' : 'Send OTP'}
            </Text>
          </TouchableOpacity>

          {selected === 'admin' &&
            <TouchableOpacity onPress={() =>navigation.navigate('SignUp')}>
              <Text style={styles.signin}>New Admin? Sign Up</Text>
            </TouchableOpacity>
          }

        </View>
      </View>
    </ImageBackground>
  );
}
