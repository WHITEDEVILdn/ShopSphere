document.getElementById('login').onsubmit = async e => {
  e.preventDefault();
  try {
    await api('/api/auth/login', 'POST', formData(e.target));
    location.href = '/';
  } catch (error) { toast(error.message); }
};
document.getElementById('register').onsubmit = async e => {
  e.preventDefault();
  try {
    await api('/api/auth/register', 'POST', formData(e.target));
    e.target.reset();
    toast('Account created. Please sign in.');
  } catch (error) { toast(error.message); }
};
