<script setup>
import { ref, onMounted } from 'vue'

const form = ref({
  id: null,
  name: '',
  address: '', // Matches Java order: Name -> Address -> Email -> Telephone
  email: '',
  telephone: ''
})

const customers = ref([])

const fetchCustomers = async () => {
  try {
    const response = await fetch('/api/customer')
    if (response.ok) customers.value = await response.json()
  } catch (error) {
    console.error('Error:', error)
  }
}

const editCustomer = (customer) => {
  form.value = { ...customer };
  window.scrollTo({ top: 0, behavior: 'smooth' });
}

const createCustomer = async () => {
  try {
    const response = await fetch('/api/customer', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form.value)
    })
    if (response.ok) {
      resetForm()
      await fetchCustomers()
    }
  } catch (error) {
    console.error('Error:', error)
  }
}

const saveUpdate = async () => {
  try {
    // Create a clean object that matches your Java Entity order exactly
    const updatePayload = {
      id: form.value.id,
      name: form.value.name,
      address: form.value.address,
      email: form.value.email,
      telephone: form.value.telephone
    };

    const response = await fetch(`/api/customer/${form.value.id}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(updatePayload) // Send the explicitly mapped payload
    });

    if (response.ok) {
      resetForm();
      await fetchCustomers();
    }
  } catch (error) {
    console.error('Error during update:', error);
  }
}

const deleteCustomer = async (id) => {
  if (!confirm('Delete this customer?')) return;
  try {
    const response = await fetch(`/api/customer/${id}`, { method: 'DELETE' });
    if (response.ok) await fetchCustomers();
  } catch (error) {
    console.error('Error:', error);
  }
}

const resetForm = () => {
  form.value = { id: null, name: '', address: '', email: '', telephone: '' };
}

onMounted(fetchCustomers)
</script>

<template>
  <div class="max-w-4xl mx-auto p-8 font-sans">
    <h1 class="font-bold text-slate-600 mb-6" style="font-size: 24px;">Customer Management</h1>

    <section style="background: #f8fafc; border: 1px solid #cbd5e1; padding: 20px; border-radius: 8px; margin-bottom: 30px; width: 400px;">
      <h2 class="font-bold mb-4">{{ form.id ? 'Edit Customer' : 'Add New Customer' }}</h2>
      <form @submit.prevent="form.id ? saveUpdate() : createCustomer()">
        <div style="display: grid; gap: 10px;">
          <input v-model="form.name" placeholder="Name" required style="padding: 8px; border: 1px solid #ccc;"/>
          <input v-model="form.address" placeholder="Address" style="padding: 8px; border: 1px solid #ccc;"/>
          <input v-model="form.email" type="email" placeholder="Email" required style="padding: 8px; border: 1px solid #ccc;"/>
          <input v-model="form.telephone" placeholder="Telephone" style="padding: 8px; border: 1px solid #ccc;"/>

          <div style="display: flex; gap: 10px; margin-top: 10px;">
            <button type="submit" style="background: #2563eb; color: white; padding: 10px 20px; border: none; cursor: pointer; border-radius: 4px;">
              {{ form.id ? 'Save Changes' : 'Submit' }}
            </button>
            <button v-if="form.id" type="button" @click="resetForm" style="padding: 10px 20px; border: 1px solid #ccc; background: white; cursor: pointer; border-radius: 4px;">Cancel</button>
          </div>
        </div>
      </form>
    </section>

    <table class="w-full border-collapse border">
      <thead>
        <tr class="bg-slate-100 text-left">
          <th class="p-2 border">Name</th>
          <th class="p-2 border">Address</th> <th class="p-2 border">Email</th>
          <th class="p-2 border">Telephone</th>
          <th class="p-2 border">Actions</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="c in customers" :key="c.id">
          <td class="p-2 border">{{ c.name }}</td>
          <td class="p-2 border">{{ c.address }}</td>
          <td class="p-2 border">{{ c.email }}</td>
          <td class="p-2 border">{{ c.telephone }}</td>
          <td class="p-2 border">
            <button @click="editCustomer(c)" style="background: orange; color: white; border: none; padding: 4px 8px; margin-right: 4px;">Edit</button>
            <button @click="deleteCustomer(c.id)" style="background: red; color: white; border: none; padding: 4px 8px;">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>